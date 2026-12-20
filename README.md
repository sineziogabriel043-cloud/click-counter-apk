# Contador de Cliques (APK Android)

App Android simples: um contador que aumenta ao tocar no botão, com botão para zerar e contagem salva no aparelho.

## Funcionalidades

- Mostra o número de cliques em destaque
- Botão **+ 1 CLIQUE** para incrementar
- Botão **Zerar contador**
- O valor é salvo com `SharedPreferences` e preservado ao fechar o app

## Como compilar

Requisitos: JDK 17, Android SDK (platform `android-35` e build-tools `35.0.0`).

1. Abra uma terminal na pasta do projeto.
2. Rode `gradlew assembleRelease` (Windows) ou `./gradlew assembleRelease`.
3. O APK gerado fica em `app/build/outputs/apk/release/app-release.apk`.

> O APK de release é assinado com a chave de debug padrão do Android, para ser instalável sem configuração extra. Para publicar na Play Store, gere sua própria chave de assinatura.

## Download

Baixe o APK pronto na aba [Releases](../../releases).
