package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionAuditPolicies {
    private CashPositionAuditPolicies() {}

    public static List<String> mergeCashPositionAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a cash position audit score falls in. */
    public static String classifyCashPositionAudit(double score) {
        if (score < 16.8) {
            return "medium";
        }
        if (score < 33.1) {
            return "critical";
        }
        if (score < 38.8) {
            return "ok";
        }
        if (score < 40.9) {
            return "watch";
        }
        return "minimal";
    }

    public static String cashPositionAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 86552.0, in order. */
    public static int cashPositionAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86552.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
