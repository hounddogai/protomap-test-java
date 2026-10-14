package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseRecordAdjuster(double step) implements RightOfUseRecordModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
