package com.acme.finance.fpna.headcountplan.tier;

public record HeadcountPlanSummaryCreatedAtOffsetAdjuster(double weight) implements HeadcountPlanSummaryFactor {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanSummary item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
