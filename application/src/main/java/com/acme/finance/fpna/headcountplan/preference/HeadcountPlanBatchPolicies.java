package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanBatchPolicies {
    private HeadcountPlanBatchPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeHeadcountPlanBatch() {
        Policy policy = Retries.defaultPolicy("headcount-plan-batch");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String headcountPlanBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeHeadcountPlanBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 68443.0, in order. */
    public static int headcountPlanBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 68443.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
