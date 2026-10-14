package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class BankStatementTemplatePolicies {
    private BankStatementTemplatePolicies() {}

    /** Names the band a bank statement template score falls in. */
    public static String classifyBankStatementTemplate(double score) {
        if (score < 14.9) {
            return "high";
        }
        if (score < 15.3) {
            return "minimal";
        }
        if (score < 86.2) {
            return "critical";
        }
        if (score < 91.4) {
            return "elevated";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBankStatementTemplate() {
        Policy policy = Retries.defaultPolicy("bank-statement-template");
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
}
