package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BankStatementSlotPolicies {
    private BankStatementSlotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBankStatementSlot() {
        Policy policy = Retries.defaultPolicy("bank-statement-slot");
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

    /** Puts a bank statement slot code in its canonical BSS- form. */
    public static String normalizeBankStatementSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSS-")) {
            return clean;
        }
        return String.format("BSS-%s", clean.replace(" ", "-"));
    }
}
