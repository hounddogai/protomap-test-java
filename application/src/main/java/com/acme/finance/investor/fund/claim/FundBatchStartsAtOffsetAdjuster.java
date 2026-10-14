package com.acme.finance.investor.fund.claim;

public record FundBatchStartsAtOffsetAdjuster(double weight) implements FundBatchModifier {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(FundBatch item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
