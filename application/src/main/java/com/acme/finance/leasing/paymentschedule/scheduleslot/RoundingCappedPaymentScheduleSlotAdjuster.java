package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedPaymentScheduleSlotAdjuster(double step) implements CappedPaymentScheduleSlotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedPaymentScheduleSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
