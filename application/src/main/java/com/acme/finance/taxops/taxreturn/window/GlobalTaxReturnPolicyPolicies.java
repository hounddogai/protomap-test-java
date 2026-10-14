package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class GlobalTaxReturnPolicyPolicies {
    private GlobalTaxReturnPolicyPolicies() {}

    public static String globalTaxReturnPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalTaxReturnPolicy() {
        Policy policy = Retries.defaultPolicy("global-tax-return-policy");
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

    /** Puts a global tax return policy code in its canonical GTRP- form. */
    public static String normalizeGlobalTaxReturnPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GTRP-")) {
            return clean;
        }
        return String.format("GTRP-%s", clean.replace(" ", "-"));
    }

    public static double globalTaxReturnPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
