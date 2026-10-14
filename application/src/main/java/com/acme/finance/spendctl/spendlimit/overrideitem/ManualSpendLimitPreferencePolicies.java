package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualSpendLimitPreferencePolicies {
    private ManualSpendLimitPreferencePolicies() {}

    /** Names the band a manual spend limit preference score falls in. */
    public static String classifyManualSpendLimitPreference(double score) {
        if (score < 28.2) {
            return "medium";
        }
        if (score < 41.8) {
            return "ok";
        }
        if (score < 89.2) {
            return "minimal";
        }
        if (score < 90.3) {
            return "elevated";
        }
        return "low";
    }

    public static String manualSpendLimitPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a manual spend limit preference code in its canonical MSLP- form. */
    public static String normalizeManualSpendLimitPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MSLP-")) {
            return clean;
        }
        return String.format("MSLP-%s", clean.replace(" ", "-"));
    }

    public static int manualSpendLimitPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
