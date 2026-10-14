package com.acme.finance.leasing.paymentschedule.scheduleslot;

public final class ScheduledPaymentScheduleScores {
    private ScheduledPaymentScheduleScores() {}

    /** Starts a scheduled payment schedule score in status draft. */
    public static ScheduledPaymentScheduleScore newScheduledPaymentScheduleScore(String code, String name) {
        return new ScheduledPaymentScheduleScore(
                code,
                name,
                "",
                "",
                "",
                "",
                "",
                0.0,
                0,
                "",
                0.0,
                ScheduledPaymentScheduleScoreStatus.DRAFT);
    }
}
