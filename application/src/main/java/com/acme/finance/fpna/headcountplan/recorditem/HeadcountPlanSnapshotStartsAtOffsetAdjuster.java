package com.acme.finance.fpna.headcountplan.recorditem;

public record HeadcountPlanSnapshotStartsAtOffsetAdjuster(double weight) implements HeadcountPlanSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanSnapshot item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
