package com.acme.finance.credit.covenant.audit;

public record BatchedCovenantNoticeRateOffsetAdjuster(double weight) implements BatchedCovenantNoticeStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(BatchedCovenantNotice item, double value) {
        return value + item.getRate() * weight;
    }
}
