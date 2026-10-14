package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationNoticePolicies {
    private AllocationNoticePolicies() {}

    public static List<String> mergeAllocationNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a allocation notice code in its canonical AN- form. */
    public static String normalizeAllocationNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AN-")) {
            return clean;
        }
        return String.format("AN-%s", clean.replace(" ", "-"));
    }

    public static int allocationNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 57145.0, in order. */
    public static int allocationNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57145.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
