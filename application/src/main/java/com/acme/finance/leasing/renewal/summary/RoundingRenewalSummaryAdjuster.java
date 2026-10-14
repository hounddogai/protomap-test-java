package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalSummaryAdjuster(double step) implements RenewalSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
