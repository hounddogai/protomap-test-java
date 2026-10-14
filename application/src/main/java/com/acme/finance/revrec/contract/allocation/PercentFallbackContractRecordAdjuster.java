package com.acme.finance.revrec.contract.allocation;

public record PercentFallbackContractRecordAdjuster(double percent) implements FallbackContractRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackContractRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
