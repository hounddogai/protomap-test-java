package com.acme.finance.investor.fund.claim;

public record FundNoticeCapacityOffsetAdjuster(double weight) implements FundNoticeStep {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(FundNotice item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
