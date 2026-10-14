package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingSegmentAdjuster(double step) implements FilingSegmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
