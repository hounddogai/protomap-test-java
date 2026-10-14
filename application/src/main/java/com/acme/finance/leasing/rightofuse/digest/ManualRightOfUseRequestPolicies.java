package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualRightOfUseRequestPolicies {
    private ManualRightOfUseRequestPolicies() {}

    /** Names the band a manual right of use request score falls in. */
    public static String classifyManualRightOfUseRequest(double score) {
        if (score < 30.4) {
            return "minimal";
        }
        if (score < 63.3) {
            return "critical";
        }
        if (score < 84.7) {
            return "elevated";
        }
        if (score < 85.7) {
            return "ok";
        }
        return "low";
    }

    public static double manualRightOfUseRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.0;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String manualRightOfUseRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a manual right of use request code in its canonical MROUR- form. */
    public static String normalizeManualRightOfUseRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MROUR-")) {
            return clean;
        }
        return String.format("MROUR-%s", clean.replace(" ", "-"));
    }
}
