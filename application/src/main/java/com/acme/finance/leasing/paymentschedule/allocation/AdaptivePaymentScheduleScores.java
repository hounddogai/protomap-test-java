package com.acme.finance.leasing.paymentschedule.allocation;

public final class AdaptivePaymentScheduleScores {
    private AdaptivePaymentScheduleScores() {}

    /** Starts a adaptive payment schedule score in status created. */
    public static AdaptivePaymentScheduleScore newAdaptivePaymentScheduleScore(String code, String title) {
        return new AdaptivePaymentScheduleScore(code, title, false, 0, 0, AdaptivePaymentScheduleScoreStatus.CREATED);
    }
}
