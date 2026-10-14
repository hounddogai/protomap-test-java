package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CreditLineBundlePolicies {
    private CreditLineBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCreditLineBundle() {
        Policy policy = Retries.defaultPolicy("credit-line-bundle");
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

    public static double creditLineBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a credit line bundle code in its canonical CLB- form. */
    public static String normalizeCreditLineBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLB-")) {
            return clean;
        }
        return String.format("CLB-%s", clean.replace(" ", "-"));
    }
}
