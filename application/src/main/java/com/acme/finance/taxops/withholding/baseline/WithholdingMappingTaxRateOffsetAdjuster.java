package com.acme.finance.taxops.withholding.baseline;

public record WithholdingMappingTaxRateOffsetAdjuster(double weight) implements WithholdingMappingStep {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(WithholdingMapping item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
