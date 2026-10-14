package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class TaxLotLedgerPolicies {
    private TaxLotLedgerPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxLotLedger() {
        Policy policy = Retries.defaultPolicy("tax-lot-ledger");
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

    /** Names the band a tax lot ledger score falls in. */
    public static String classifyTaxLotLedger(double score) {
        if (score < 43.3) {
            return "elevated";
        }
        if (score < 88.5) {
            return "high";
        }
        return "critical";
    }

    public static int taxLotLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
