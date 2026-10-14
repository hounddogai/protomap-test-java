package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackContractRecordAdjuster(double step) implements FallbackContractRecordStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackContractRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
