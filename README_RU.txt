SCHOOL GLASS — проект Android-приложения и виджета для Honor

В архив добавлен GitHub Actions workflow:
.github/workflows/build-apk.yml

Он автоматически собирает APK при push в ветку main. Также сборку можно запустить вручную во вкладке Actions.

СБОРКА БЕЗ ПК (через Termux + GitHub):
1. Создайте новый пустой репозиторий на https://github.com/new (например, school-glass). Не добавляйте README, .gitignore или лицензию.
2. Установите Termux из F-Droid: https://f-droid.org/packages/com.termux/
3. В Termux выполните:
   pkg update -y
   pkg install git unzip -y
4. Скачайте ZIP проекта в папку Download телефона. В Termux выполните:
   termux-setup-storage
   cd ~/storage/downloads
   unzip -o SchoolGlass_project.zip -d school-glass-upload
   cd school-glass-upload/SchoolGlass
5. Настройте Git:
   git init
   git branch -M main
   git add .
   git commit -m "Add School Glass project"
6. В GitHub откройте Settings → Developer settings → Personal access tokens → Fine-grained tokens → Generate new token.
   Выберите только созданный репозиторий и разрешение Contents: Read and write. Срок действия выберите короткий.
7. В Termux выполните, подставив имя аккаунта и адрес репозитория:
   git remote add origin https://github.com/ВАШ_АККАУНТ/school-glass.git
   git push -u origin main
   На запрос Username введите имя GitHub. На запрос Password вставьте токен. Не отправляйте токен никому и не публикуйте его.
8. На GitHub откройте репозиторий → Actions → Build School Glass APK. Дождитесь зелёной галочки.
9. Откройте завершённый запуск workflow → внизу Artifacts → School-Glass-APK. Скачайте ZIP-архив артефакта.
10. Распакуйте его на телефоне. Внутри будет app-debug.apk. Нажмите на APK и установите. Если Android спросит разрешение на установку из этого источника, разрешите его только для приложения, которым открываете файл.

ПОВТОРНАЯ СБОРКА:
После изменения файлов в проекте из папки проекта выполните:
   git add .
   git commit -m "Update schedule"
   git push
GitHub Actions соберёт новую версию. Для запуска вручную: Actions → Build School Glass APK → Run workflow.

ПРИМЕЧАНИЯ:
- Нужен интернет; сборка идёт на серверах GitHub, не на телефоне.
- GitHub может запросить подтверждение аккаунта.
- Не храните токен в командах, скриншотах или публичных сообщениях.
- APK debug предназначен для личной установки и тестирования.
- В исходной фотографии кабинеты 322 и 312 у информатики в понедельник отображены неоднозначно; сейчас в проекте стоит 312* как предварительное значение.
- Виджет показывает первые три урока дня. Нажатие на заголовок/первый урок открывает приложение.
- После установки добавьте виджет через удержание пустого места на рабочем столе → Виджеты → School Glass.
