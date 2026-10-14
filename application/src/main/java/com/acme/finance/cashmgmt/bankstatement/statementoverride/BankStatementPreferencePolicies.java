package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class BankStatementPreferencePolicies {
    private BankStatementPreferencePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBankStatementPreference() {
        Policy policy = Retries.defaultPolicy("bank-statement-preference");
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

    public static String bankStatementPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
