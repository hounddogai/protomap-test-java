package com.acme.finance.leasing.paymentschedule.slot;

public record PaymentScheduleSlotTenorDaysOffsetAdjuster(double weight) implements PaymentScheduleSlotModifier {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleSlot item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
