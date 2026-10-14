package com.acme.finance.leasing.paymentschedule.item;

public record PaymentScheduleItemMarginOffsetAdjuster(double weight) implements PaymentScheduleItemAdjuster {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleItem item, double value) {
        return value + item.getMargin() * weight;
    }
}
