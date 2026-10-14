package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalDriverRecordAdjuster(double step) implements GlobalDriverRecordFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalDriverRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
