package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class VarianceAgreementPolicies {
    private VarianceAgreementPolicies() {}

    public static String varianceAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static List<String> mergeVarianceAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 97409.0, in order. */
    public static int varianceAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97409.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a variance agreement score falls in. */
    public static String classifyVarianceAgreement(double score) {
        if (score < 50.5) {
            return "medium";
        }
        if (score < 61.1) {
            return "critical";
        }
        return "high";
    }
}
