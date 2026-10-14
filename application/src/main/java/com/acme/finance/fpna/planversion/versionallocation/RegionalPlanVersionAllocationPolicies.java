package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalPlanVersionAllocationPolicies {
    private RegionalPlanVersionAllocationPolicies() {}

    public static List<String> mergeRegionalPlanVersionAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 16146.0, in order. */
    public static int regionalPlanVersionAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 16146.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a regional plan version allocation code in its canonical RPVA- form. */
    public static String normalizeRegionalPlanVersionAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RPVA-")) {
            return clean;
        }
        return String.format("RPVA-%s", clean.replace(" ", "-"));
    }

    public static int regionalPlanVersionAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
