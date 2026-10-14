package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionAuditPolicies {
    private PlanVersionAuditPolicies() {}

    /** Names the band a plan version audit score falls in. */
    public static String classifyPlanVersionAudit(double score) {
        if (score < 84.9) {
            return "ok";
        }
        if (score < 99.4) {
            return "elevated";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 22555.0, in order. */
    public static int planVersionAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 22555.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String planVersionAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergePlanVersionAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
