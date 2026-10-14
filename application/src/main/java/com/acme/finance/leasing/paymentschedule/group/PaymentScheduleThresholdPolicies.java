package com.acme.finance.leasing.paymentschedule.group;

import java.util.Locale;

public final class PaymentScheduleThresholdPolicies {
    private PaymentScheduleThresholdPolicies() {}

    /** Names the band a payment schedule threshold score falls in. */
    public static String classifyPaymentScheduleThreshold(double score) {
        if (score < 39.3) {
            return "minimal";
        }
        if (score < 52.6) {
            return "watch";
        }
        return "ok";
    }

    /** Puts a payment schedule threshold code in its canonical PST- form. */
    public static String normalizePaymentScheduleThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PST-")) {
            return clean;
        }
        return String.format("PST-%s", clean.replace(" ", "-"));
    }
}
