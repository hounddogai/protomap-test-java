package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class FallbackBankStatementRecordPolicies {
    private FallbackBankStatementRecordPolicies() {}

    /** Counts how many amounts fit in a budget of 54102.0, in order. */
    public static int fallbackBankStatementRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54102.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackBankStatementRecord() {
        Policy policy = Retries.defaultPolicy("fallback-bank-statement-record");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
