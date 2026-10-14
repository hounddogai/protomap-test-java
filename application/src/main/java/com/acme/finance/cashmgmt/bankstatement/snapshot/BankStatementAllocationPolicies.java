package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class BankStatementAllocationPolicies {
    private BankStatementAllocationPolicies() {}

    /** Names the band a bank statement allocation score falls in. */
    public static String classifyBankStatementAllocation(double score) {
        if (score < 10.2) {
            return "minimal";
        }
        if (score < 14.2) {
            return "ok";
        }
        if (score < 60.2) {
            return "medium";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBankStatementAllocation() {
        Policy policy = Retries.defaultPolicy("bank-statement-allocation");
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

    public static String bankStatementAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
