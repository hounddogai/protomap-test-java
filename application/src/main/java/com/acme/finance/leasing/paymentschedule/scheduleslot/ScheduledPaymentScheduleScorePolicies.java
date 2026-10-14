package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduledPaymentScheduleScorePolicies {
    private ScheduledPaymentScheduleScorePolicies() {}

    public static double scheduledPaymentScheduleScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a scheduled payment schedule score code in its canonical SPSS- form. */
    public static String normalizeScheduledPaymentScheduleScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPSS-")) {
            return clean;
        }
        return String.format("SPSS-%s", clean.replace(" ", "-"));
    }
}
