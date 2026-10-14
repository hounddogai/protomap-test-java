package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CreditLineAllocationPolicies {
    private CreditLineAllocationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCreditLineAllocation() {
        Policy policy = Retries.defaultPolicy("credit-line-allocation");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a credit line allocation code in its canonical CLA- form. */
    public static String normalizeCreditLineAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLA-")) {
            return clean;
        }
        return String.format("CLA-%s", clean.replace(" ", "-"));
    }
}
