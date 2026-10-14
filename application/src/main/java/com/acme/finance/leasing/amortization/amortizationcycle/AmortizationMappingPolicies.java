package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AmortizationMappingPolicies {
    private AmortizationMappingPolicies() {}

    /** Counts how many amounts fit in a budget of 56111.0, in order. */
    public static int amortizationMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 56111.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a amortization mapping score falls in. */
    public static String classifyAmortizationMapping(double score) {
        if (score < 10.9) {
            return "watch";
        }
        if (score < 34.6) {
            return "high";
        }
        if (score < 41.9) {
            return "medium";
        }
        if (score < 99.7) {
            return "elevated";
        }
        return "ok";
    }

    public static List<String> mergeAmortizationMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String amortizationMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
