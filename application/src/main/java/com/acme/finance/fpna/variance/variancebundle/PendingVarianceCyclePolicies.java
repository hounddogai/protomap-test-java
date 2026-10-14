package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingVarianceCyclePolicies {
    private PendingVarianceCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingVarianceCycle() {
        Policy policy = Retries.defaultPolicy("pending-variance-cycle");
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

    /** Counts how many amounts fit in a budget of 90607.0, in order. */
    public static int pendingVarianceCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90607.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String pendingVarianceCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergePendingVarianceCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
