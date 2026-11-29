# android-engineering-toolkit

Small, dependency-light building blocks for production Android apps, extracted from patterns used in
large government-scale apps.

| Module | What it gives you |
|---|---|
| `mvi-core` | `MviViewModel<State, Intent, Effect>` – single state stream + one-shot effects (MVI design pattern) |
| `network-result` | `ApiResult` + `safeApiCall` – typed errors, retry with exponential backoff on I/O and 5xx, cancellation-safe |
| `secure-store` | Keystore-backed AES-256-GCM key-value store + `pinnedOkHttpClient` for certificate pinning |

## Usage
```kotlin
// MVI
class HomeViewModel : MviViewModel<HomeState, HomeIntent, HomeEffect>(HomeState()) {
    override suspend fun handle(intent: HomeIntent) { /* reduce with setState { copy(...) } */ }
}

// Network
val result = safeApiCall { api.verifyGstin(gstin) }

// Secure storage
val store = SecureStore(context)
store.putString("token", token)
```

## Status
Initial version. Add unit tests and publish via JitPack (tag a release) or Maven Central before sharing.
License: Apache-2.0 (add a LICENSE file).
