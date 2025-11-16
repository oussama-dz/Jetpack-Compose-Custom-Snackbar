# 🎨 Custom Snackbar for Jetpack Compose

A beautiful, reusable custom Snackbar component for Jetpack Compose that supports multiple message types (Success, Error, Warning) with custom styling and theming.

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-0095D5?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)

## ✨ Features

- 🎯 **Multiple Types**: Success, Error, Warning, and Default variants
- 🎨 **Custom Styling**: Unique colors for each message type
- 🔄 **Fully Reusable**: Easy to integrate across your entire project
- 🚀 **Production Ready**: Clean, maintainable code following best practices
- ⚡ **Lightweight**: Minimal code with maximum functionality

## 📸 Screenshots

<!-- Add your screenshots here -->
| Success                                                                                                                                          | Error              | Warning                                                                                                                                          | Default                                                                                                                                          |
|--------------------------------------------------------------------------------------------------------------------------------------------------|--------------------|--------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------|
| ![Success](https://www.dropbox.com/scl/fi/88dtbut47bzafw911vcxg/Screenshot_20251115_172036.png?rlkey=d2g99cp1iyiuke3bdej3y344w&st=nqetk3tr&dl=1) | ![Error](https://www.dropbox.com/scl/fi/pd4lnrrg18rtgwlzt9veq/Screenshot_20251115_172124.png?rlkey=vjkyrtncd8m8jad08wvo8in1c&st=pugsqd49&dl=1)         | ![Warning](https://www.dropbox.com/scl/fi/4m7kf5wpzixod40jpk9mt/Screenshot_20251115_172137.png?rlkey=founyxsmltltjlpxy8vowkrcy&st=6xc8s91i&dl=1) | ![Default](https://www.dropbox.com/scl/fi/epeb8dun6aghzavhz0j6h/Screenshot_20251115_172142.png?rlkey=z9xpa0vrkyp0ao433n9are2kj&st=q9beqgpv&dl=1) |

## 🎥 Video Tutorial

Watch the full tutorial on YouTube: [Custom Snackbar in Jetpack Compose Tutorial](https://www.youtube.com/watch?v=ZvP_wSpyT2I)

## 🚀 Quick Start

### 1. Define Snackbar Types

```kotlin
enum class SnackbarType(
    val containerColor: Color,
    val contentColor: Color = Color.White,
) {
    SUCCESS(containerColor = Color(0xFF4CAF50)),
    ERROR(containerColor = Color(0xFFF44336)),
    WARNING(containerColor = Color(0xFFFF9800)),
    DEFAULT(containerColor = Color.DarkGray);
}
```

### 2. Create Custom Visuals

```kotlin
data class CustomSnackbarVisuals(
    override val message: String,
    override val actionLabel: String? = null,
    override val duration: SnackbarDuration = SnackbarDuration.Short,
    override val withDismissAction: Boolean = false,
    val type: SnackbarType = SnackbarType.DEFAULT,
) : SnackbarVisuals
```

### 3. Add Extension Function

```kotlin
suspend fun SnackbarHostState.showCustomSnackbar(
    message: String,
    type: SnackbarType = SnackbarType.DEFAULT,
    actionLabel: String? = null,
    duration: SnackbarDuration = SnackbarDuration.Short,
    withDismissAction: Boolean = false,
): SnackbarResult {
    return showSnackbar(
        CustomSnackbarVisuals(
            message = message,
            actionLabel = actionLabel,
            duration = duration,
            withDismissAction = withDismissAction,
            type = type
        )
    )
}
```

### 4. Set Up in Your UI

```kotlin
val snackbarHostState = remember { SnackbarHostState() }
val scope = rememberCoroutineScope()

Scaffold(
    snackbarHost = {
        SnackbarHost(
            hostState = snackbarHostState,
            snackbar = { data ->
                val visuals = data.visuals as? CustomSnackbarVisuals
                val type = visuals?.type ?: SnackbarType.DEFAULT

                Snackbar(
                    snackbarData = data,
                    shape = RoundedCornerShape(16.dp),
                    containerColor = type.containerColor,
                    contentColor = type.contentColor
                )
            }
        )
    }
) { innerPadding ->
    // Your content here
}
```

### 5. Show the Snackbar

```kotlin
Button(
    onClick = {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            
            snackbarHostState.showCustomSnackbar(
                message = "Operation completed successfully!",
                type = SnackbarType.SUCCESS
            )
        }
    }
) {
    Text("Show Success")
}
```

## 💡 Usage Examples

### Success Message
```kotlin
snackbarHostState.showCustomSnackbar(
    message = "Profile updated successfully!",
    type = SnackbarType.SUCCESS
)
```

### Error Message with Action
```kotlin
val result = snackbarHostState.showCustomSnackbar(
    message = "Failed to load data",
    type = SnackbarType.ERROR,
    actionLabel = "Retry",
    duration = SnackbarDuration.Long
)

if (result == SnackbarResult.ActionPerformed) {
    // Handle retry action
}
```

### Warning Message
```kotlin
snackbarHostState.showCustomSnackbar(
    message = "Low battery mode enabled",
    type = SnackbarType.WARNING,
    withDismissAction = true
)
```

## 🛠️ Customization

### Add Custom Colors

Easily extend the `SnackbarType` enum with your own types:

```kotlin
enum class SnackbarType(
    val containerColor: Color,
    val contentColor: Color = Color.White,
) {
    SUCCESS(containerColor = Color(0xFF4CAF50)),
    ERROR(containerColor = Color(0xFFF44336)),
    WARNING(containerColor = Color(0xFFFF9800)),
    INFO(containerColor = Color(0xFF2196F3)),  // New type
    DEFAULT(containerColor = Color.DarkGray);
}
```

### Add Icons

```kotlin
enum class SnackbarType(
    val containerColor: Color,
    val contentColor: Color = Color.White,
    val icon: ImageVector
) {
    SUCCESS(
        containerColor = Color(0xFF4CAF50),
        icon = Icons.Default.CheckCircle
    ),
    // ... other types
}
```

## 👨‍💻 Author

**Ouss Dev**
- YouTube: [Ouss Dev](https://www.youtube.com/@oussdev)
- Blog: [Ouss Codes](https://blog.oussdev.com)

## 🌟 Show Your Support

Give a ⭐️ if this project helped you!