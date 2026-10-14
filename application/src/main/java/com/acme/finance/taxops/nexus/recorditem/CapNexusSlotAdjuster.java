package com.acme.finance.taxops.nexus.recorditem;

public record CapNexusSlotAdjuster(double cap) implements NexusSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusSlot item, double value) {
        return Math.min(value, cap);
    }
}
