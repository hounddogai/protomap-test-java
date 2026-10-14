package com.acme.finance.fpna.allocation.slot;

public record LenientAllocationBundleTaxRateOffsetAdjuster(double weight) implements LenientAllocationBundleStep {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(LenientAllocationBundle item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
