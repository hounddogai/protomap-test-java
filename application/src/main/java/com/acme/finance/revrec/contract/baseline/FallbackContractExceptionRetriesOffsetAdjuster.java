package com.acme.finance.revrec.contract.baseline;

public record FallbackContractExceptionRetriesOffsetAdjuster(
        double weight) implements FallbackContractExceptionModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(FallbackContractException item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
