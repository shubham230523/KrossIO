# KrossIO

**KrossIO** is a comprehensive Kotlin Multiplatform library that provides powerful, cross-platform file I/O capabilities. Built for modern multiplatform development, it enables seamless text file operations, binary file handling, and zip archive management across Android, iOS, macOS, and Linux platforms.

## 🚀 Features

### Core File Operations
- **Text File Handling**: Read and write text files with configurable charset encoding/decoding
- **Binary File Access**: Random access binary file operations with position-based reading/writing
- **Cross-Platform Compatibility**: Unified API across all supported platforms
- **Coroutine Support**: Built-in suspend functions for async operations using `Dispatchers.IO`

### Advanced Capabilities
- **Zip Archive Management**: Full zip and zip64 support with compression algorithms
- **Memory-Efficient Buffers**: ByteBuffer and UByteBuffer implementations with endian control
- **Text Processing**: Advanced text parsing with TextBuffer for complex file parsing scenarios
- **Charset Support**: Multiple charset implementations including UTF-8, ISO-8859-1, UTF-16, and more
- **Base64 Encoding**: Pure Kotlin Base64 implementation
- **BitSet Operations**: Java-compatible BitSet implementation for bit-level operations
- **URI Handling**: RFC-compliant URI parsing and building

## 📱 Supported Platforms

- **Android**: x64, Arm64 ABIs
- **iOS**: x64, Arm64, Simulator Arm64  
- **macOS**: x64, Arm64
- **Linux**: x64, Arm64
- **JVM**: Desktop applications

## 🛠 Installation

Add KrossIO to your project using Gradle:

```kotlin
dependencies {
    implementation("io.github.krossio:kross-io:0.3.0")
}
```

## 💡 Quick Start

### Text File Operations

```kotlin
// Write text with specific encoding
TextFile(File("example.txt"), Charset(Charsets.Utf8), FileMode.Write).use {
    it.writeLine("Hello, KrossIO!")
}

// Read text line by line
TextFile(File("example.txt"), Charset(Charsets.Utf8)).use {
    val line = it.readLine()
    println(line)
}
```

### Binary File Access

```kotlin
// Random access binary operations
RawFile(File("data.bin")).use {
    val buffer = ByteBuffer(1024)
    it.read(buffer)
    // Process binary data...
}
```

### Zip File Management

```kotlin
// Create zip with custom entries
ZipFile(File("archive.zip"), FileMode.Write).use {
    it.zipFile(sourceFile)
    it.zipDirectory(sourceDirectory)
    
    // Add custom entry
    ZipEntry("custom.txt").apply {
        it.addEntry(this) {
            Charset(Charsets.Utf8).encode("Custom content")
        }
    }
}

// Read zip contents
ZipFile(File("archive.zip")).use { zip ->
    zip.entries.forEach { entry ->
        zip.readEntry(entry) { _, content, _ ->
            println("Read ${content.size} bytes from ${entry.name}")
        }
    }
}
```

### Advanced Text Processing

```kotlin
// Complex text parsing with TextBuffer
TextFile(File("complex.txt"), Charset(Charsets.Utf8)).use { file ->
    val buffer = file.textBuffer
    buffer.forEachLine { line ->
        if (line.startsWith("#")) {
            // Process comment
        } else {
            // Process data line
        }
    }
}
```

## 🏗 Architecture

KrossIO follows Kotlin Multiplatform best practices with:

- **Common Code**: Platform-independent implementations in `commonMain`
- **Platform-Specific**: Native implementations using expect/actual for file system access
- **Compression**: Platform-optimized compression (Deflate on Android, Deflate + LZMA on Apple)
- **Memory Management**: Efficient buffer handling with automatic resource management

## 🧪 Testing

The library includes comprehensive test suites:

```bash
# Run all tests
./gradlew test

# Platform-specific tests
./gradlew :KrossIO:androidTest
./gradlew :KrossIO:iosX64Test  
./gradlew :KrossIO:linuxX64Test
```

## 📚 API Documentation

### Core Classes

- **File**: Cross-platform file system operations
- **TextFile**: Text file I/O with charset support
- **RawFile**: Binary file operations with random access
- **ZipFile**: Zip archive creation and extraction
- **TextBuffer**: Advanced text parsing and processing
- **ByteBuffer/UByteBuffer**: Memory-efficient binary data handling

### Utilities

- **Charset**: Multiple encoding implementations
- **Base64**: Encoding/decoding operations
- **BitSet**: Bit manipulation utilities
- **URI**: RFC-compliant URI handling
- **Path**: File path operations

## 🤝 Contributing

Contributions are welcome! Please feel free to submit issues and pull requests.

## 📄 License

This project is licensed under the Apache License 2.0 - see the [License.md](License.md) file for details.