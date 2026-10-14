package com.acme.finance.taxops.withholding.baseline;

public record WithholdingBaselineRateOffsetAdjuster(double weight) implements WithholdingBaselineFactor {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(WithholdingBaseline item, double value) {
        return value + item.getRate() * weight;
    }
}
