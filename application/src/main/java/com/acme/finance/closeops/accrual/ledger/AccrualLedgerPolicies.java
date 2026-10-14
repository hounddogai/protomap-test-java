package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AccrualLedgerPolicies {
    private AccrualLedgerPolicies() {}

    /** Counts how many amounts fit in a budget of 71053.0, in order. */
    public static int accrualLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71053.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a accrual ledger score falls in. */
    public static String classifyAccrualLedger(double score) {
        if (score < 34.6) {
            return "elevated";
        }
        if (score < 61.0) {
            return "medium";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualLedger() {
        Policy policy = Retries.defaultPolicy("accrual-ledger");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeAccrualLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
