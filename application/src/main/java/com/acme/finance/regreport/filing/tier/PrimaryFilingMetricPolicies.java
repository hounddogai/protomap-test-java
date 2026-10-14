package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryFilingMetricPolicies {
    private PrimaryFilingMetricPolicies() {}

    /** Puts a primary filing metric code in its canonical PFM- form. */
    public static String normalizePrimaryFilingMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PFM-")) {
            return clean;
        }
        return String.format("PFM-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePrimaryFilingMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int primaryFilingMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
