package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultJournalPreferencePolicies {
    private DefaultJournalPreferencePolicies() {}

    /** Puts a default journal preference code in its canonical DJP- form. */
    public static String normalizeDefaultJournalPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DJP-")) {
            return clean;
        }
        return String.format("DJP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 56930.0, in order. */
    public static int defaultJournalPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 56930.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeDefaultJournalPreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a default journal preference score falls in. */
    public static String classifyDefaultJournalPreference(double score) {
        if (score < 48.1) {
            return "low";
        }
        if (score < 64.3) {
            return "high";
        }
        if (score < 96.8) {
            return "watch";
        }
        return "elevated";
    }
}
