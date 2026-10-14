package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedNavExceptionPolicies {
    private WeightedNavExceptionPolicies() {}

    public static List<String> mergeWeightedNavExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a weighted nav exception code in its canonical WNE- form. */
    public static String normalizeWeightedNavExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WNE-")) {
            return clean;
        }
        return String.format("WNE-%s", clean.replace(" ", "-"));
    }

    public static int weightedNavExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
