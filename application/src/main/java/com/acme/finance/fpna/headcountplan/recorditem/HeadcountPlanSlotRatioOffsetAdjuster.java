package com.acme.finance.fpna.headcountplan.recorditem;

public record HeadcountPlanSlotRatioOffsetAdjuster(double weight) implements HeadcountPlanSlotStep {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanSlot item, double value) {
        return value + item.getRatio() * weight;
    }
}
