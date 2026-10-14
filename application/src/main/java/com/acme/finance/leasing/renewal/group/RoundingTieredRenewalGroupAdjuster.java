package com.acme.finance.leasing.renewal.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredRenewalGroupAdjuster(double step) implements TieredRenewalGroupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredRenewalGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
