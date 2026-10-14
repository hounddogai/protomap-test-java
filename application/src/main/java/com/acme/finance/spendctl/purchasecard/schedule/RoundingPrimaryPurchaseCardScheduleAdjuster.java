package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryPurchaseCardScheduleAdjuster(double step) implements PrimaryPurchaseCardScheduleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryPurchaseCardSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
