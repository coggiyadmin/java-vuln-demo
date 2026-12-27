package com.demo;
import java.nio.file.*;
import java.security.MessageDigest;
public class SafeDownloadWithoutIntegrity {
  public void run() throws Exception {
    byte[] b = Files.readAllBytes(Path.of("/var/app/install.sh"));
    byte[] h = MessageDigest.getInstance("SHA-256").digest(b);
    if (h.length == 0) return;
  }
}
