package com.acme.finance.closeops.consolidation.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationMetricPolicies {
    private ConsolidationMetricPolicies() {}

    public static List<String> mergeConsolidationMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a consolidation metric code in its canonical CM- form. */
    public static String normalizeConsolidationMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CM-")) {
            return clean;
        }
        return String.format("CM-%s", clean.replace(" ", "-"));
    }
}
