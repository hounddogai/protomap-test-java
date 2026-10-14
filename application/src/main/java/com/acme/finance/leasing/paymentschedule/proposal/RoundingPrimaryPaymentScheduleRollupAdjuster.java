package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryPaymentScheduleRollupAdjuster(
        double step) implements PrimaryPaymentScheduleRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryPaymentScheduleRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
