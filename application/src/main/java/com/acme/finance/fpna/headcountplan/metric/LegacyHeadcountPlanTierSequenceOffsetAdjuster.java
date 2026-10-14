package com.acme.finance.fpna.headcountplan.metric;

public record LegacyHeadcountPlanTierSequenceOffsetAdjuster(double weight) implements LegacyHeadcountPlanTierFactor {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(LegacyHeadcountPlanTier item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
