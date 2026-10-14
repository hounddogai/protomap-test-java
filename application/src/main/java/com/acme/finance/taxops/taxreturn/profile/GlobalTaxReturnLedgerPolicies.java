package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class GlobalTaxReturnLedgerPolicies {
    private GlobalTaxReturnLedgerPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalTaxReturnLedger() {
        Policy policy = Retries.defaultPolicy("global-tax-return-ledger");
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

    /** Counts how many amounts fit in a budget of 63689.0, in order. */
    public static int globalTaxReturnLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 63689.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a global tax return ledger score falls in. */
    public static String classifyGlobalTaxReturnLedger(double score) {
        if (score < 50.8) {
            return "high";
        }
        if (score < 64.4) {
            return "medium";
        }
        if (score < 97.3) {
            return "critical";
        }
        return "elevated";
    }
}
