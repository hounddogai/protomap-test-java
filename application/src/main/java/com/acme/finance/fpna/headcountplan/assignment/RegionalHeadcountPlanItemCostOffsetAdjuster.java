package com.acme.finance.fpna.headcountplan.assignment;

public record RegionalHeadcountPlanItemCostOffsetAdjuster(double weight) implements RegionalHeadcountPlanItemStep {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(RegionalHeadcountPlanItem item, double value) {
        return value + item.getCost() * weight;
    }
}
