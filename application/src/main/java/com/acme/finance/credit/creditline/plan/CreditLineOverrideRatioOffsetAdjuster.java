package com.acme.finance.credit.creditline.plan;

public record CreditLineOverrideRatioOffsetAdjuster(double weight) implements CreditLineOverrideFactor {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(CreditLineOverride item, double value) {
        return value + item.getRatio() * weight;
    }
}
