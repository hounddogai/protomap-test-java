package com.acme.finance.fpna.headcountplan.recorditem;

public record PercentHeadcountPlanSnapshotAdjuster(double percent) implements HeadcountPlanSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
