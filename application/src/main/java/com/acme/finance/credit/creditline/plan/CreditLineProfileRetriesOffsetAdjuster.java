package com.acme.finance.credit.creditline.plan;

public record CreditLineProfileRetriesOffsetAdjuster(double weight) implements CreditLineProfileFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(CreditLineProfile item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
