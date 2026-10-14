package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusSlotAdjuster(double step) implements NexusSlotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
