package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalLimitBreachBudgetPolicies {
    private GlobalLimitBreachBudgetPolicies() {}

    /** Counts how many amounts fit in a budget of 93359.0, in order. */
    public static int globalLimitBreachBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 93359.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String globalLimitBreachBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static List<String> mergeGlobalLimitBreachBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a global limit breach budget code in its canonical GLBB- form. */
    public static String normalizeGlobalLimitBreachBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GLBB-")) {
            return clean;
        }
        return String.format("GLBB-%s", clean.replace(" ", "-"));
    }
}
