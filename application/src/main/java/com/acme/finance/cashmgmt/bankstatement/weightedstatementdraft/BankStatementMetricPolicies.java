package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class BankStatementMetricPolicies {
    private BankStatementMetricPolicies() {}

    public static int bankStatementMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static double bankStatementMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.31;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBankStatementMetric() {
        Policy policy = Retries.defaultPolicy("bank-statement-metric");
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

    /** Names the band a bank statement metric score falls in. */
    public static String classifyBankStatementMetric(double score) {
        if (score < 20.5) {
            return "medium";
        }
        if (score < 34.7) {
            return "low";
        }
        if (score < 40.5) {
            return "watch";
        }
        if (score < 87.3) {
            return "minimal";
        }
        return "high";
    }
}
