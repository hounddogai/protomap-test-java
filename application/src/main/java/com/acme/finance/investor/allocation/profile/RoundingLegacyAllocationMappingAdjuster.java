package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyAllocationMappingAdjuster(double step) implements LegacyAllocationMappingFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyAllocationMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
