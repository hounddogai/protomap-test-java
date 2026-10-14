package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingDriverManifestPolicies {
    private PendingDriverManifestPolicies() {}

    /** Names the band a pending driver manifest score falls in. */
    public static String classifyPendingDriverManifest(double score) {
        if (score < 67.7) {
            return "elevated";
        }
        if (score < 75.9) {
            return "watch";
        }
        if (score < 97.8) {
            return "high";
        }
        return "ok";
    }

    public static String pendingDriverManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a pending driver manifest code in its canonical PDM- form. */
    public static String normalizePendingDriverManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PDM-")) {
            return clean;
        }
        return String.format("PDM-%s", clean.replace(" ", "-"));
    }
}
