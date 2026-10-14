package com.acme.finance.credit.creditline.notice;

public record CreditLineNoticeRetriesOffsetAdjuster(double weight) implements CreditLineNoticeStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(CreditLineNotice item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
