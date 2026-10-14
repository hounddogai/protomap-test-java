package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AccrualSnapshotPolicies {
    private AccrualSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualSnapshot() {
        Policy policy = Retries.defaultPolicy("accrual-snapshot");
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

    /** Names the band a accrual snapshot score falls in. */
    public static String classifyAccrualSnapshot(double score) {
        if (score < 50.4) {
            return "medium";
        }
        if (score < 52.9) {
            return "critical";
        }
        if (score < 98.6) {
            return "ok";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 79836.0, in order. */
    public static int accrualSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79836.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeAccrualSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
