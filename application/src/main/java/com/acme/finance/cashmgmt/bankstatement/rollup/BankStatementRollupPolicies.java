package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.numbers.Numbers;

public final class BankStatementRollupPolicies {
    private BankStatementRollupPolicies() {}

    /** Names the band a bank statement rollup score falls in. */
    public static String classifyBankStatementRollup(double score) {
        if (score < 19.5) {
            return "minimal";
        }
        if (score < 28.6) {
            return "medium";
        }
        if (score < 47.5) {
            return "critical";
        }
        if (score < 94.0) {
            return "ok";
        }
        return "watch";
    }

    public static String bankStatementRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
