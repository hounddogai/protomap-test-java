package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitTargetPolicies {
    private SpendLimitTargetPolicies() {}

    public static List<String> mergeSpendLimitTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 86809.0, in order. */
    public static int spendLimitTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86809.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a spend limit target code in its canonical SLT- form. */
    public static String normalizeSpendLimitTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLT-")) {
            return clean;
        }
        return String.format("SLT-%s", clean.replace(" ", "-"));
    }
}
