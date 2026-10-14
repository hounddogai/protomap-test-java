package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineSlotAdjuster(double step) implements CreditLineSlotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
