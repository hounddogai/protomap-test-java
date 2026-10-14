package com.acme.finance.fpna.headcountplan.planbundle;

public record HeadcountPlanGroupExposureOffsetAdjuster(double weight) implements HeadcountPlanGroupStep {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanGroup item, double value) {
        return value + item.getExposure() * weight;
    }
}
