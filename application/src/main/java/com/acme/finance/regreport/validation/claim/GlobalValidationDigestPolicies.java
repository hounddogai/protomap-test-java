package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class GlobalValidationDigestPolicies {
    private GlobalValidationDigestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalValidationDigest() {
        Policy policy = Retries.defaultPolicy("global-validation-digest");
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

    /** Puts a global validation digest code in its canonical GVD- form. */
    public static String normalizeGlobalValidationDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GVD-")) {
            return clean;
        }
        return String.format("GVD-%s", clean.replace(" ", "-"));
    }
}
