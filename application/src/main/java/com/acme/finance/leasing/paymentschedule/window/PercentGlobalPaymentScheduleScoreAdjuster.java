package com.acme.finance.leasing.paymentschedule.window;

public record PercentGlobalPaymentScheduleScoreAdjuster(double percent) implements GlobalPaymentScheduleScoreFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalPaymentScheduleScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
