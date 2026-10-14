package com.acme.finance.taxops.withholding.bundle;

public record WithholdingBundleCeilingOffsetAdjuster(double weight) implements WithholdingBundleFactor {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(WithholdingBundle item, double value) {
        return value + item.getCeiling() * weight;
    }
}
