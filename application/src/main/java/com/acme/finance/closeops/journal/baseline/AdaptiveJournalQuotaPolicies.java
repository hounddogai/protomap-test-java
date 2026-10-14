package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveJournalQuotaPolicies {
    private AdaptiveJournalQuotaPolicies() {}

    /** Puts a adaptive journal quota code in its canonical AJQ- form. */
    public static String normalizeAdaptiveJournalQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AJQ-")) {
            return clean;
        }
        return String.format("AJQ-%s", clean.replace(" ", "-"));
    }

    public static double adaptiveJournalQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.28;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeAdaptiveJournalQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
