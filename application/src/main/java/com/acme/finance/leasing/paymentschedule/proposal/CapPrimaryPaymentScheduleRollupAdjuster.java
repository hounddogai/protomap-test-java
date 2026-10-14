package com.acme.finance.leasing.paymentschedule.proposal;

public record CapPrimaryPaymentScheduleRollupAdjuster(double cap) implements PrimaryPaymentScheduleRollupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryPaymentScheduleRollup item, double value) {
        return Math.min(value, cap);
    }
}
