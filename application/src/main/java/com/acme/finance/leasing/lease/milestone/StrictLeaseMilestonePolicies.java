package com.acme.finance.leasing.lease.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictLeaseMilestonePolicies {
    private StrictLeaseMilestonePolicies() {}

    public static List<String> mergeStrictLeaseMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int strictLeaseMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a strict lease milestone code in its canonical SLM- form. */
    public static String normalizeStrictLeaseMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLM-")) {
            return clean;
        }
        return String.format("SLM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 82054.0, in order. */
    public static int strictLeaseMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 82054.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
