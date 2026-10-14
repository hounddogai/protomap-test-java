package com.acme.finance.taxops.nexus.overrideitem;

public record CapBatchedNexusProfileAdjuster(double cap) implements BatchedNexusProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedNexusProfile item, double value) {
        return Math.min(value, cap);
    }
}
