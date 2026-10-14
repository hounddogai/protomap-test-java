package com.acme.finance.leasing.paymentschedule.score;

public record PaymentScheduleEntryTaxRateOffsetAdjuster(double weight) implements PaymentScheduleEntryAdjuster {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleEntry item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
