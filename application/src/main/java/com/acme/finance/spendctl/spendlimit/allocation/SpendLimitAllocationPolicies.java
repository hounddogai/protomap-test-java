package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitAllocationPolicies {
    private SpendLimitAllocationPolicies() {}

    /** Puts a spend limit allocation code in its canonical SLA- form. */
    public static String normalizeSpendLimitAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLA-")) {
            return clean;
        }
        return String.format("SLA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 64430.0, in order. */
    public static int spendLimitAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64430.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeSpendLimitAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
