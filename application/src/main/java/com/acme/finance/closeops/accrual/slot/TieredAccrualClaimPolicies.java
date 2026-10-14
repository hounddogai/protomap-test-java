package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TieredAccrualClaimPolicies {
    private TieredAccrualClaimPolicies() {}

    /** Puts a tiered accrual claim code in its canonical TAC- form. */
    public static String normalizeTieredAccrualClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TAC-")) {
            return clean;
        }
        return String.format("TAC-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredAccrualClaim() {
        Policy policy = Retries.defaultPolicy("tiered-accrual-claim");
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
}
