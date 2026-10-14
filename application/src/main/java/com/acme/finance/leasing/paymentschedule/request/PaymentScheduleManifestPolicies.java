package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PaymentScheduleManifestPolicies {
    private PaymentScheduleManifestPolicies() {}

    public static int paymentScheduleManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a payment schedule manifest code in its canonical PSM- form. */
    public static String normalizePaymentScheduleManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSM-")) {
            return clean;
        }
        return String.format("PSM-%s", clean.replace(" ", "-"));
    }

    public static String paymentScheduleManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePaymentScheduleManifest() {
        Policy policy = Retries.defaultPolicy("payment-schedule-manifest");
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
}
