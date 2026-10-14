package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduledPaymentScheduleProposalPolicies {
    private ScheduledPaymentScheduleProposalPolicies() {}

    public static int scheduledPaymentScheduleProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static String scheduledPaymentScheduleProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a scheduled payment schedule proposal code in its canonical SPSP- form. */
    public static String normalizeScheduledPaymentScheduleProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPSP-")) {
            return clean;
        }
        return String.format("SPSP-%s", clean.replace(" ", "-"));
    }
}
