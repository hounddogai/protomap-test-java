package com.acme.finance.leasing.paymentschedule.window;

public final class GlobalPaymentScheduleScores {
    private GlobalPaymentScheduleScores() {}

    /** Starts a global payment schedule score in status idle. */
    public static GlobalPaymentScheduleScore newGlobalPaymentScheduleScore(String code, String label) {
        return new GlobalPaymentScheduleScore(code, label, "", 0, 0, 0.0, GlobalPaymentScheduleScoreStatus.IDLE);
    }
}
