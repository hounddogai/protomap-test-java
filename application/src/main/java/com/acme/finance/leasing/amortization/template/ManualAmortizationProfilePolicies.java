package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualAmortizationProfilePolicies {
    private ManualAmortizationProfilePolicies() {}

    /** Puts a manual amortization profile code in its canonical MAP- form. */
    public static String normalizeManualAmortizationProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MAP-")) {
            return clean;
        }
        return String.format("MAP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a manual amortization profile score falls in. */
    public static String classifyManualAmortizationProfile(double score) {
        if (score < 31.2) {
            return "minimal";
        }
        if (score < 73.6) {
            return "elevated";
        }
        if (score < 81.3) {
            return "medium";
        }
        return "watch";
    }

    public static int manualAmortizationProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static List<String> mergeManualAmortizationProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
