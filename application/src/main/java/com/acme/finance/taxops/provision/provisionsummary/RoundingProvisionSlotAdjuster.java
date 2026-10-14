package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingProvisionSlotAdjuster(double step) implements ProvisionSlotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ProvisionSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
