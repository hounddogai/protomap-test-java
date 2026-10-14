package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DriverExceptionPolicies {
    private DriverExceptionPolicies() {}

    /** Names the band a driver exception score falls in. */
    public static String classifyDriverException(double score) {
        if (score < 5.0) {
            return "minimal";
        }
        if (score < 40.2) {
            return "critical";
        }
        if (score < 63.4) {
            return "ok";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDriverException() {
        Policy policy = Retries.defaultPolicy("driver-exception");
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

    /** Puts a driver exception code in its canonical DE- form. */
    public static String normalizeDriverExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DE-")) {
            return clean;
        }
        return String.format("DE-%s", clean.replace(" ", "-"));
    }

    public static double driverExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.64;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
