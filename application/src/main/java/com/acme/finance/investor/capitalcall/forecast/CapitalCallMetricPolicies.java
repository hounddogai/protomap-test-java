package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallMetricPolicies {
    private CapitalCallMetricPolicies() {}

    public static String capitalCallMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a capital call metric code in its canonical CCM- form. */
    public static String normalizeCapitalCallMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CCM-")) {
            return clean;
        }
        return String.format("CCM-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeCapitalCallMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 10023.0, in order. */
    public static int capitalCallMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10023.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
