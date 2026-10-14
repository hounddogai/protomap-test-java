package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PrimaryPolicyBreachOverridePolicies {
    private PrimaryPolicyBreachOverridePolicies() {}

    /** Puts a primary policy breach override code in its canonical PPBO- form. */
    public static String normalizePrimaryPolicyBreachOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PPBO-")) {
            return clean;
        }
        return String.format("PPBO-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryPolicyBreachOverride() {
        Policy policy = Retries.defaultPolicy("primary-policy-breach-override");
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
}
