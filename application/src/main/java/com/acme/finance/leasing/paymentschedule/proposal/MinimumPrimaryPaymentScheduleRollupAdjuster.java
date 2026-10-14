package com.acme.finance.leasing.paymentschedule.proposal;

public record MinimumPrimaryPaymentScheduleRollupAdjuster(
        double minimum) implements PrimaryPaymentScheduleRollupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryPaymentScheduleRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
