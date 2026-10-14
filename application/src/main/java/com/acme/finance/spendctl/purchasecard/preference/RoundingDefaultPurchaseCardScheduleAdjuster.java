package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultPurchaseCardScheduleAdjuster(double step) implements DefaultPurchaseCardScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultPurchaseCardSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
