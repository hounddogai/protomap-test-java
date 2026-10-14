package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BankStatementProposalPolicies {
    private BankStatementProposalPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBankStatementProposal() {
        Policy policy = Retries.defaultPolicy("bank-statement-proposal");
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

    /** Puts a bank statement proposal code in its canonical BSP- form. */
    public static String normalizeBankStatementProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSP-")) {
            return clean;
        }
        return String.format("BSP-%s", clean.replace(" ", "-"));
    }
}
