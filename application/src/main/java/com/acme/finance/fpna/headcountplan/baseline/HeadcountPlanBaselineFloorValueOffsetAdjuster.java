package com.acme.finance.fpna.headcountplan.baseline;

public record HeadcountPlanBaselineFloorValueOffsetAdjuster(double weight) implements HeadcountPlanBaselineModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanBaseline item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
