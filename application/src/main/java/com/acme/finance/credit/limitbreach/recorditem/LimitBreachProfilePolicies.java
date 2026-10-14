package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LimitBreachProfilePolicies {
    private LimitBreachProfilePolicies() {}

    /** Puts a limit breach profile code in its canonical LBP- form. */
    public static String normalizeLimitBreachProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LBP-")) {
            return clean;
        }
        return String.format("LBP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLimitBreachProfile() {
        Policy policy = Retries.defaultPolicy("limit-breach-profile");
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
}
