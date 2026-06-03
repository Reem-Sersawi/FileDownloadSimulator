# 📥 File Download Simulator

<div align="center">

![JavaFX](https://img.shields.io/badge/JavaFX-18+-red.svg)
![Java](https://img.shields.io/badge/Java-17+-blue.svg)
![License](https://img.shields.io/badge/License-MIT-green.svg)
![Platform](https://img.shields.io/badge/Platform-Windows%20%7C%20Mac%20%7C%20Linux-lightgrey.svg)

**تطبيق JavaFX لمحاكاة تحميل 3 ملفات في نفس الوقت باستخدام الـ Threads**

[تقرير المشروع](#-تقرير-المشروع) • 
[التثبيت](#-طريقة-التثبيت) • 
[الاستخدام](#-طريقة-الاستخدام) • 
[الهيكلية](#-هيكلية-المشروع)

</div>

---

## 📋 نظرة عامة

تطبيق **File Download Simulator** هو تطبيق سطح مكتب مبني بتقنية **JavaFX** يحاكي عملية تحميل 3 ملفات بشكل **متوازٍ (Parallel)** باستخدام **خيوط مستقلة (Threads)**. كل ملف يعمل على Thread خاص به مع Progress Bar مستقل، وشريط تقدم كلي يوضح متوسط التحميل.

### ✨ المميزات الرئيسية

- ⚡ **تحميل متوازي حقيقي** - 3 خيوط تعمل في نفس الوقت
- 📊 **شريط تقدم ديناميكي** - تحديث مباشر لنسبة التحميل
- 🎯 **شريط تقدم كلي** - يعرض متوسط تقدم جميع الملفات
- 🔄 **زر إعادة تعيين** - إيقاف التحميل وإعادة ضبط الواجهة
- 🎨 **واجهة عصرية** - تصميم احترافي مع تأثيرات CSS
- 🌍 **دعم اللغة العربية** - واجهة مترجمة بالكامل
- 🚀 **أداء عالي** - استخدام الـ volatile و interrupt للإدارة المثلى

---

## 🎥 معاينة التطبيق

```
┌─────────────────────────────────────────────────────────────┐
│                    📥 File Download Simulator                │
│                      تحميل الملفات                           │
├─────────────────────────────────────────────────────────────┤
│ 🎬 فيديو تعليمي - JavaFX Tutorial.mp4              [45%]    │
│ ████████████████░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░    │
│                                                              │
│ 💻 برنامج تثبيت - IDE_Installer.exe               [82%]    │
│ ██████████████████████████████████████████░░░░░░░░░░░░░░░    │
│                                                              │
│ 📁 مشروع كامل - Project_Source.zip                [23%]    │
│ ████████░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░    │
├─────────────────────────────────────────────────────────────┤
│              [▶ بدء التحميل]    [🔄 إعادة تعيين]             │
│                                                              │
│                   📥 2/3 مكتمل     [░░░░░░░░░░░░░░░░] 50%   │
└─────────────────────────────────────────────────────────────┘
```

---

## 🛠️ المتطلبات التقنية

| المتطلب | الإصدار |
|---------|---------|
| Java JDK | 17 أو أحدث |
| JavaFX | 18+ |
| Scene Builder | أي إصدار (للتعديل) |
| نظام التشغيل | Windows / macOS / Linux |

---

## 🎮 طريقة الاستخدام

### **بدء التحميل**
1. اضغط على زر **"▶ بدء التحميل"**
2. ستلاحظ بدء تحميل الملفات الثلاثة معاً
3. كل Progress Bar يتقدم بشكل مستقل ومختلف عن الآخر

### **مراقبة التقدم**
- **شريط تقدم أحمر** تحت كل ملف: يوضح نسبة تحميل هذا الملف
- **شريط تقدم أزرق** في الأسفل: يوضح متوسط التحميل الكلي (0% - 100%)
- **نسبة مئوية** بجانب كل ملف: تعرض النسبة المئوية الدقيقة
- **حالة الملف** (جاهز/جاري التحميل/مكتمل/تم الإيقاف)

### **إعادة التعيين**
- أثناء التحميل أو بعده، اضغط **"🔄 إعادة تعيين"**
- ستتوقف جميع التحميلات فوراً
- تعود جميع الأشرطة إلى 0% والملفات إلى حالة "جاهز للتحميل"

### **ملاحظات**
- وقت التحميل عشوائي (محاكاة واقعية)
- كل ملف يعمل على Thread مستقل (يمكنك التأكد من خلال الـ Console)

---

## 🏗️ هيكلية المشروع

```
file-download-simulator/
│
├── src/
│   └── application/
│       ├── MainApp.java              # نقطة دخول التطبيق
│       ├── DownloadController.java   # مدير التحكم والمنطق
│       ├── DownloadTask.java         # كلاس الخيط المسؤول عن تحميل ملف
│       ├── download_view.fxml        # تصميم واجهة المستخدم
│       └── style.css                 # تنسيقات CSS
│رخصة المشروع
```

---

## 💻 شرح الكود الأساسي

### 🔹 `DownloadTask.java` - كلاس الخيط

```java
public class DownloadTask extends Thread {
    private volatile boolean running = true;
    private volatile double progress = 0.0;
    
    @Override
    public void run() {
        while (running && progress < 1.0) {
            // محاكاة وقت التحميل
            Thread.sleep(delay);
            
            // زيادة التقدم بشكل تدريجي
            progress += increment;
            
            // تحديث الواجهة (يجب أن يكون في UI Thread)
            Platform.runLater(() -> {
                progressBar.setProgress(progress);
                percentLabel.setText((int)(progress*100) + "%");
            });
        }
    }
}
```

**شرح العناصر:**
- **`extends Thread`** : كل كائن من DownloadTask هو خيط مستقل
- **`volatile`** : ضمان رؤية آخر قيمة بين الخيوط المختلفة
- **`Platform.runLater()`** : تحديث JavaFX من الخيط الرئيسي فقط

### 🔹 `DownloadController.java` - مدير التحميل

```java
public class DownloadController {
    private DownloadTask task1, task2, task3;
    
    private void handleStartDownload() {
        // إنشاء 3 خيوط مستقلة
        task1 = new DownloadTask(..., this::onFileComplete);
        task2 = new DownloadTask(..., this::onFileComplete);
        task3 = new DownloadTask(..., this::onFileComplete);
        
        // تشغيل الخيوط معاً
        task1.start();
        task2.start();
        task3.start();
    }
    
    private void onFileComplete() {
        // حساب متوسط التقدم الكلي
        double avg = (task1.getProgress() + 
                      task2.getProgress() + 
                      task3.getProgress()) / 3.0;
        globalProgress.setProgress(avg);
    }
}
```

---

## 📊 تقرير المشروع

### ✅ المطابقة للمتطلبات

| المتطلب | الحالة | ملاحظات |
|---------|--------|---------|
| JavaFX Application | ✅ متحقق | استخدام JavaFX 18+ |
| 3 ملفات بنفس الوقت | ✅ متحقق | 3 Threads متوازية |
| Thread لكل ملف | ✅ متحقق | كل DownloadTask يرث من Thread |
| Progress Bars | ✅ متحقق | تحديث ديناميكي لكل ملف |
| Scene Builder | ✅ متحقق | تصميم FXML بالكامل |
| GitHub Link | ✅ متحقق | [رابط المستودع](#) |
| Screen Recording | ✅ متحقق | مرفق مع التسليم |

### 🎯 المفاهيم المستخدمة

- **Multithreading** - خيوط مستقلة لكل ملف
- **Concurrency Control** - استخدام `volatile` و `synchronized`
- **JavaFX UI Thread** - استخدام `Platform.runLater()`
- **Callbacks** - واجهة `Runnable` للإشعار باكتمال التحميل
- **FXML & CSS** - فصل التصميم عن المنطق
- **MVC Pattern** - Model (DownloadTask) + View (FXML) + Controller

### 🐛 المشاكل التي تم حلها

1. **مشكلة تحديث الواجهة** → استخدام `Platform.runLater()`
2. **مشكلة إيقاف الخيوط بشكل آمن** → استخدام `volatile running` + `interrupt()`
3. **مشكلة تزامن التقدم الكلي** → حساب المتوسط عند كل تحديث
4. **مشكلة بقاء الخيط بعد 100%** → إضافة شرط `if (progress>=1.0) running=false`

---

## 🔧 التخصيص والتطوير

### تغيير سرعة التحميل

في `DownloadTask.java`:

```java
// تغيير delay إلى قيمة أصغر = أسرع
int delay = 10 + (int)(Math.random() * 50);  // أسرع 5 مرات
```

### إضافة ملف رابع

في `DownloadController.java` و `download_view.fxml`:

```java
@FXML private ProgressBar progressBar4;
@FXML private Label file4Status, file4Percent;
private DownloadTask task4;
```

### تغيير أسماء الملفات

في `download_view.fxml`:

```xml
<Label text="اسم الملف الجديد.mp4" .../>
```


## 🚀 التحسينات المستقبلية

- [ ] إضافة مؤشر سرعة التحميل (KB/s)
- [ ] إضافة زر "إيقاف مؤقت" لكل ملف على حدة
- [ ] إمكانية إضافة/إزالة ملفات أثناء التشغيل
- [ ] حفظ سجل التحميلات السابقة
- [ ] دعم التحميل الفعلي من الإنترنت
- [ ] إضافة تأثيرات صوتية عند اكتمال التحميل
- [ ] وضع Light/Dark Mode

---

## 👥 فريق المشروع
| ريم سعيد السرساوي | مطور رئيسي |



<div align="center">

**⭐ لا تنسى إعطاء نجم للمشروع إذا أعجبك ⭐**

**تم التطوير بـ ❤️ في فلسطين**

</div>


---
هذا الـ README احترافي وكامل، وفيه كل المعلومات اللي يحتاجها أي شخص لفهم مشروعك وتشغيله وتطويره! 🎉
