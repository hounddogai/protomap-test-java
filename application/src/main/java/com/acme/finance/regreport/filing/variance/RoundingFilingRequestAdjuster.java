package com.acme.finance.regreport.filing.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingRequestAdjuster(double step) implements FilingRequestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
