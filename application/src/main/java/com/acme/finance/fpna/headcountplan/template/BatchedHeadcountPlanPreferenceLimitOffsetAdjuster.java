package com.acme.finance.fpna.headcountplan.template;

public record BatchedHeadcountPlanPreferenceLimitOffsetAdjuster(
        double weight) implements BatchedHeadcountPlanPreferenceFactor {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(BatchedHeadcountPlanPreference item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
