package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingEstimateAdjuster(double step) implements FilingEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
