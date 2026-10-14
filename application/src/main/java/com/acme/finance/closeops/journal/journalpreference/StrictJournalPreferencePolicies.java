package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictJournalPreferencePolicies {
    private StrictJournalPreferencePolicies() {}

    public static String strictJournalPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a strict journal preference score falls in. */
    public static String classifyStrictJournalPreference(double score) {
        if (score < 21.4) {
            return "medium";
        }
        if (score < 44.3) {
            return "elevated";
        }
        if (score < 81.6) {
            return "minimal";
        }
        if (score < 83.7) {
            return "critical";
        }
        return "low";
    }

    /** Puts a strict journal preference code in its canonical SJP- form. */
    public static String normalizeStrictJournalPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SJP-")) {
            return clean;
        }
        return String.format("SJP-%s", clean.replace(" ", "-"));
    }
}
