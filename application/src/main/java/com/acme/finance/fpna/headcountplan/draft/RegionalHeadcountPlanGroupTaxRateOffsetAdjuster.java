package com.acme.finance.fpna.headcountplan.draft;

public record RegionalHeadcountPlanGroupTaxRateOffsetAdjuster(
        double weight) implements RegionalHeadcountPlanGroupFactor {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(RegionalHeadcountPlanGroup item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
