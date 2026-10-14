package com.acme.finance.fpna.headcountplan.target;

public record PercentFallbackHeadcountPlanSlotAdjuster(double percent) implements FallbackHeadcountPlanSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackHeadcountPlanSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
