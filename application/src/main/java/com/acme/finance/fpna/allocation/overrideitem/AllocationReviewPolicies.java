package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationReviewPolicies {
    private AllocationReviewPolicies() {}

    public static List<String> mergeAllocationReviewLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 54421.0, in order. */
    public static int allocationReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54421.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int allocationReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a allocation review code in its canonical AR- form. */
    public static String normalizeAllocationReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AR-")) {
            return clean;
        }
        return String.format("AR-%s", clean.replace(" ", "-"));
    }
}
