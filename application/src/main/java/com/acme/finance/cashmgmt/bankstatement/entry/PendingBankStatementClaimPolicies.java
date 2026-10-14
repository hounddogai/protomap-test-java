package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingBankStatementClaimPolicies {
    private PendingBankStatementClaimPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingBankStatementClaim() {
        Policy policy = Retries.defaultPolicy("pending-bank-statement-claim");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a pending bank statement claim code in its canonical PBSC- form. */
    public static String normalizePendingBankStatementClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBSC-")) {
            return clean;
        }
        return String.format("PBSC-%s", clean.replace(" ", "-"));
    }
}
