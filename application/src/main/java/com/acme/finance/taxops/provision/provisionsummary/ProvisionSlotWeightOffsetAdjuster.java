package com.acme.finance.taxops.provision.provisionsummary;

public record ProvisionSlotWeightOffsetAdjuster(double weight) implements ProvisionSlotModifier {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(ProvisionSlot item, double value) {
        return value + item.getWeight() * weight;
    }
}
