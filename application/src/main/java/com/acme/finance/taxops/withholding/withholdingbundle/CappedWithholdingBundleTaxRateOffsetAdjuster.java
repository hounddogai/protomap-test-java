package com.acme.finance.taxops.withholding.withholdingbundle;

public record CappedWithholdingBundleTaxRateOffsetAdjuster(double weight) implements CappedWithholdingBundleModifier {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(CappedWithholdingBundle item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
