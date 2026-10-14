package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanRecordAdjuster(double step) implements HeadcountPlanRecordFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
