package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalCreditLineSlotAdjuster(double step) implements RegionalCreditLineSlotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalCreditLineSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
