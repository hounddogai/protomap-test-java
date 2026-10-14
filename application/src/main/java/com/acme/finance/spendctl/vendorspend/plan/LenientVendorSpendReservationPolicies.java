package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LenientVendorSpendReservationPolicies {
    private LenientVendorSpendReservationPolicies() {}

    public static double lenientVendorSpendReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientVendorSpendReservation() {
        Policy policy = Retries.defaultPolicy("lenient-vendor-spend-reservation");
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

    /** Names the band a lenient vendor spend reservation score falls in. */
    public static String classifyLenientVendorSpendReservation(double score) {
        if (score < 9.9) {
            return "high";
        }
        if (score < 12.6) {
            return "critical";
        }
        return "minimal";
    }
}
