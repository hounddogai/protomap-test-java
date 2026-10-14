package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LegacyBankStatementRulePolicies {
    private LegacyBankStatementRulePolicies() {}

    public static int legacyBankStatementRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyBankStatementRule() {
        Policy policy = Retries.defaultPolicy("legacy-bank-statement-rule");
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

    public static double legacyBankStatementRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
