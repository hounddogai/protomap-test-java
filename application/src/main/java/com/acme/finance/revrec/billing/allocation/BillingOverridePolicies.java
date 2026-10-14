package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BillingOverridePolicies {
    private BillingOverridePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBillingOverride() {
        Policy policy = Retries.defaultPolicy("billing-override");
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

    /** Puts a billing override code in its canonical BO- form. */
    public static String normalizeBillingOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BO-")) {
            return clean;
        }
        return String.format("BO-%s", clean.replace(" ", "-"));
    }
}
