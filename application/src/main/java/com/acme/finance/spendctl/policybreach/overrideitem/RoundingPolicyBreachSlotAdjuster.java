package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachSlotAdjuster(double step) implements PolicyBreachSlotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
