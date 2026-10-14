package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalCashPositionSnapshotPolicies {
    private GlobalCashPositionSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalCashPositionSnapshot() {
        Policy policy = Retries.defaultPolicy("global-cash-position-snapshot");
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

    public static List<String> mergeGlobalCashPositionSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 6799.0, in order. */
    public static int globalCashPositionSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 6799.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
