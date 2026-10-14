package com.acme.finance.taxops.provision.provisionsummary;

public record CapProvisionSlotAdjuster(double cap) implements ProvisionSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionSlot item, double value) {
        return Math.min(value, cap);
    }
}
