package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record CappedPaymentScheduleSlotInterestRateOffsetAdjuster(
        double weight) implements CappedPaymentScheduleSlotAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(CappedPaymentScheduleSlot item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
