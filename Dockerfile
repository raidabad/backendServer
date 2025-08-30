# استخدم صورة Kotlin الرسمية مع JDK 17
FROM openjdk:17-jdk-slim

# أنشئ مجلد للعمل داخلياً
WORKDIR /app

# انسخ ملفات Gradle أولاً لتسريع البناء (التخزين المؤقت)
COPY build.gradle.kts settings.gradle.kts gradlew ./
COPY gradle ./gradle

# ثبت الاعتمادات
RUN ./gradlew build -x test --no-daemon || true

# انسخ كل ملفات المشروع
COPY . .

# بناء المشروع بالكامل
RUN ./gradlew installDist --no-daemon

# البورت الذي سيعمل عليه السيرفر
EXPOSE 8080

# أمر التشغيل
CMD ["./build/install/backend-server/bin/backend-server"]
