package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalRenewalDraftPolicies {
    private RegionalRenewalDraftPolicies() {}

    /** Names the band a regional renewal draft score falls in. */
    public static String classifyRegionalRenewalDraft(double score) {
        if (score < 15.3) {
            return "elevated";
        }
        if (score < 20.2) {
            return "ok";
        }
        if (score < 72.8) {
            return "high";
        }
        return "medium";
    }

    /** Puts a regional renewal draft code in its canonical RRD- form. */
    public static String normalizeRegionalRenewalDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RRD-")) {
            return clean;
        }
        return String.format("RRD-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRegionalRenewalDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double regionalRenewalDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.93;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
