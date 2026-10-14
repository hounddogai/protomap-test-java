package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedWithholdingAgreementPolicies {
    private WeightedWithholdingAgreementPolicies() {}

    /** Counts how many amounts fit in a budget of 43513.0, in order. */
    public static int weightedWithholdingAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 43513.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double weightedWithholdingAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.58;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeWeightedWithholdingAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
