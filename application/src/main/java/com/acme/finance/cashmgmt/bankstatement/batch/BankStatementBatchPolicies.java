package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BankStatementBatchPolicies {
    private BankStatementBatchPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBankStatementBatch() {
        Policy policy = Retries.defaultPolicy("bank-statement-batch");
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

    /** Puts a bank statement batch code in its canonical BSB- form. */
    public static String normalizeBankStatementBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSB-")) {
            return clean;
        }
        return String.format("BSB-%s", clean.replace(" ", "-"));
    }
}
