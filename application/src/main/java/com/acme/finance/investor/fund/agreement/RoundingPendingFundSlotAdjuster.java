package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingFundSlotAdjuster(double step) implements PendingFundSlotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingFundSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
