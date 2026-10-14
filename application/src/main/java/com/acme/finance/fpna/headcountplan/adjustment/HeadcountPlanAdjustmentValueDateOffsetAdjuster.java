package com.acme.finance.fpna.headcountplan.adjustment;

public record HeadcountPlanAdjustmentValueDateOffsetAdjuster(double weight) implements HeadcountPlanAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanAdjustment item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
