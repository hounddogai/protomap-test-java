package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PrimaryPaymentScheduleItemPolicies {
    private PrimaryPaymentScheduleItemPolicies() {}

    /** Puts a primary payment schedule item code in its canonical PPSI- form. */
    public static String normalizePrimaryPaymentScheduleItemCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PPSI-")) {
            return clean;
        }
        return String.format("PPSI-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryPaymentScheduleItem() {
        Policy policy = Retries.defaultPolicy("primary-payment-schedule-item");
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
