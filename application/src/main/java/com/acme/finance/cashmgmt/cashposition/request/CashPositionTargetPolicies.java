package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionTargetPolicies {
    private CashPositionTargetPolicies() {}

    /** Counts how many amounts fit in a budget of 33835.0, in order. */
    public static int cashPositionTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 33835.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a cash position target score falls in. */
    public static String classifyCashPositionTarget(double score) {
        if (score < 75.7) {
            return "low";
        }
        if (score < 89.9) {
            return "minimal";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCashPositionTarget() {
        Policy policy = Retries.defaultPolicy("cash-position-target");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeCashPositionTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
