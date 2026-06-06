package org.owasp.webgoat.lessons.keplerprscan;

import java.util.Locale;
import java.util.Objects;

/**
 * Disposable helper used by Kepler PR scan validation.
 * The implementation intentionally avoids security sinks.
 */
public final class KeplerPrScanSafeHelper {

  private KeplerPrScanSafeHelper() {}

  public static String normalizeDisplayName(String value) {
    var trimmed = Objects.requireNonNullElse(value, "").trim();
    if (trimmed.isEmpty()) {
      return "anonymous";
    }
    return trimmed.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "-");
  }
}
