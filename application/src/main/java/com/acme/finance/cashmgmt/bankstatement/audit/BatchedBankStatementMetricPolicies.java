package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.List;
import java.util.Locale;

public final class BatchedBankStatementMetricPolicies {
    private BatchedBankStatementMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 34085.0, in order. */
    public static int batchedBankStatementMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34085.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a batched bank statement metric score falls in. */
    public static String classifyBatchedBankStatementMetric(double score) {
        if (score < 23.5) {
            return "critical";
        }
        if (score < 24.7) {
            return "high";
        }
        if (score < 41.9) {
            return "ok";
        }
        return "watch";
    }

    /** Puts a batched bank statement metric code in its canonical BBSM- form. */
    public static String normalizeBatchedBankStatementMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BBSM-")) {
            return clean;
        }
        return String.format("BBSM-%s", clean.replace(" ", "-"));
    }
}
