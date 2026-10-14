package com.acme.finance.leasing.paymentschedule.window;

import java.util.Locale;

public final class PaymentScheduleWindowPolicies {
    private PaymentScheduleWindowPolicies() {}

    /** Names the band a payment schedule window score falls in. */
    public static String classifyPaymentScheduleWindow(double score) {
        if (score < 3.8) {
            return "elevated";
        }
        if (score < 60.3) {
            return "ok";
        }
        if (score < 95.7) {
            return "high";
        }
        if (score < 98.3) {
            return "watch";
        }
        return "minimal";
    }

    /** Puts a payment schedule window code in its canonical PSW- form. */
    public static String normalizePaymentScheduleWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSW-")) {
            return clean;
        }
        return String.format("PSW-%s", clean.replace(" ", "-"));
    }
}
