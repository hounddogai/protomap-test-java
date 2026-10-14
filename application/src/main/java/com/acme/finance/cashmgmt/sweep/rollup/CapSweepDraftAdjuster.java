package com.acme.finance.cashmgmt.sweep.rollup;

public record CapSweepDraftAdjuster(double cap) implements SweepDraftModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepDraft item, double value) {
        return Math.min(value, cap);
    }
}
