package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultTaxLotGroupAdjuster(double step) implements DefaultTaxLotGroupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultTaxLotGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
