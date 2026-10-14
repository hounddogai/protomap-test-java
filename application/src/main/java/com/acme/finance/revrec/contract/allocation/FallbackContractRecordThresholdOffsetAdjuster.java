package com.acme.finance.revrec.contract.allocation;

public record FallbackContractRecordThresholdOffsetAdjuster(double weight) implements FallbackContractRecordStep {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(FallbackContractRecord item, double value) {
        return value + item.getThreshold() * weight;
    }
}
