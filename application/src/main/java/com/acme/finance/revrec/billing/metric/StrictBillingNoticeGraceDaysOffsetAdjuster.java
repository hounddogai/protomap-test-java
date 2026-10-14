package com.acme.finance.revrec.billing.metric;

public record StrictBillingNoticeGraceDaysOffsetAdjuster(double weight) implements StrictBillingNoticeStep {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(StrictBillingNotice item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
