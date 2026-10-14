package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingQuotaAdjuster(double step) implements FilingQuotaFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
