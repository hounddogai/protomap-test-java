package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacySpendLimitWindowPolicies {
    private LegacySpendLimitWindowPolicies() {}

    public static int legacySpendLimitWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a legacy spend limit window code in its canonical LSLW- form. */
    public static String normalizeLegacySpendLimitWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LSLW-")) {
            return clean;
        }
        return String.format("LSLW-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeLegacySpendLimitWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
