package com.acme.finance.leasing.rightofuse.request;

public record CapLegacyRightOfUseDraftAdjuster(double cap) implements LegacyRightOfUseDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyRightOfUseDraft item, double value) {
        return Math.min(value, cap);
    }
}
