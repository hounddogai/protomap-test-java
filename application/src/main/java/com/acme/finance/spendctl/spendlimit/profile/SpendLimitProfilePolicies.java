package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SpendLimitProfilePolicies {
    private SpendLimitProfilePolicies() {}

    /** Puts a spend limit profile code in its canonical SLP- form. */
    public static String normalizeSpendLimitProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLP-")) {
            return clean;
        }
        return String.format("SLP-%s", clean.replace(" ", "-"));
    }

    public static double spendLimitProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSpendLimitProfile() {
        Policy policy = Retries.defaultPolicy("spend-limit-profile");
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
