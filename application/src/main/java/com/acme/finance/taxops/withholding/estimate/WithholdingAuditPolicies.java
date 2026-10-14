package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WithholdingAuditPolicies {
    private WithholdingAuditPolicies() {}

    public static double withholdingAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 26510.0, in order. */
    public static int withholdingAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 26510.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeWithholdingAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a withholding audit score falls in. */
    public static String classifyWithholdingAudit(double score) {
        if (score < 73.0) {
            return "watch";
        }
        if (score < 97.1) {
            return "minimal";
        }
        return "medium";
    }
}
