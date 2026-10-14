package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedForecastExceptionPolicies {
    private BatchedForecastExceptionPolicies() {}

    public static int batchedForecastExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a batched forecast exception code in its canonical BFE- form. */
    public static String normalizeBatchedForecastExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BFE-")) {
            return clean;
        }
        return String.format("BFE-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeBatchedForecastExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 44003.0, in order. */
    public static int batchedForecastExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44003.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
