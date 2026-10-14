package com.acme.finance.leasing.paymentschedule.schedulerequest;

public record PercentTieredPaymentScheduleRollupAdjuster(
        double percent) implements TieredPaymentScheduleRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredPaymentScheduleRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
