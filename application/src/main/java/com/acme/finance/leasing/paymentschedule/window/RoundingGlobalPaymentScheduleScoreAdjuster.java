package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalPaymentScheduleScoreAdjuster(double step) implements GlobalPaymentScheduleScoreFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalPaymentScheduleScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
