package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptiveJournalAdjustmentPolicies {
    private AdaptiveJournalAdjustmentPolicies() {}

    /** Puts a adaptive journal adjustment code in its canonical AJA- form. */
    public static String normalizeAdaptiveJournalAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AJA-")) {
            return clean;
        }
        return String.format("AJA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a adaptive journal adjustment score falls in. */
    public static String classifyAdaptiveJournalAdjustment(double score) {
        if (score < 10.8) {
            return "medium";
        }
        if (score < 24.3) {
            return "ok";
        }
        if (score < 48.9) {
            return "critical";
        }
        return "minimal";
    }

    public static String adaptiveJournalAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
