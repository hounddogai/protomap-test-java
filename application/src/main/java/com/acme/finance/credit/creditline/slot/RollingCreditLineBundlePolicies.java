package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RollingCreditLineBundlePolicies {
    private RollingCreditLineBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingCreditLineBundle() {
        Policy policy = Retries.defaultPolicy("rolling-credit-line-bundle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a rolling credit line bundle code in its canonical RCLB- form. */
    public static String normalizeRollingCreditLineBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RCLB-")) {
            return clean;
        }
        return String.format("RCLB-%s", clean.replace(" ", "-"));
    }

    public static String rollingCreditLineBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
