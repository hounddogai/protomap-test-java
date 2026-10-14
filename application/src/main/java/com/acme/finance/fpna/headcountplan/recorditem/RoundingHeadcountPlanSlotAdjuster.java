package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanSlotAdjuster(double step) implements HeadcountPlanSlotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
