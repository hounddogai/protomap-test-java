package com.acme.finance.leasing.paymentschedule.schedulerequest;

public record CapTieredPaymentScheduleRollupAdjuster(double cap) implements TieredPaymentScheduleRollupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredPaymentScheduleRollup item, double value) {
        return Math.min(value, cap);
    }
}
