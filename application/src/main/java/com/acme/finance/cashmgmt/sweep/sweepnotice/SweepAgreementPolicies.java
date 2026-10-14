package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SweepAgreementPolicies {
    private SweepAgreementPolicies() {}

    public static List<String> mergeSweepAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String sweepAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a sweep agreement score falls in. */
    public static String classifySweepAgreement(double score) {
        if (score < 26.5) {
            return "medium";
        }
        if (score < 27.7) {
            return "watch";
        }
        if (score < 40.3) {
            return "low";
        }
        if (score < 47.6) {
            return "critical";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 38044.0, in order. */
    public static int sweepAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38044.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
