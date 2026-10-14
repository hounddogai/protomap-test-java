package com.acme.finance.taxops.provision.checkpoint;

public record LenientProvisionTierValueDateOffsetAdjuster(double weight) implements LenientProvisionTierFactor {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(LenientProvisionTier item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
