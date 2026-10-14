package com.acme.finance.fpna.headcountplan.recorditem;

public record PercentHeadcountPlanRecordAdjuster(double percent) implements HeadcountPlanRecordFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
