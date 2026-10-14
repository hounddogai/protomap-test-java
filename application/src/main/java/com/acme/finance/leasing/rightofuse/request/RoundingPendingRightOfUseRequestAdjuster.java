package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingRightOfUseRequestAdjuster(double step) implements PendingRightOfUseRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingRightOfUseRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
