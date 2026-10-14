package com.acme.finance.leasing.paymentschedule.proposal;

public record PrimaryPaymentScheduleRollupTaxRateOffsetAdjuster(
        double weight) implements PrimaryPaymentScheduleRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(PrimaryPaymentScheduleRollup item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
