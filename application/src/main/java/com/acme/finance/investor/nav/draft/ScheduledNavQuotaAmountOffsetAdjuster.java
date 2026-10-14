package com.acme.finance.investor.nav.draft;

public record ScheduledNavQuotaAmountOffsetAdjuster(double weight) implements ScheduledNavQuotaFactor {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(ScheduledNavQuota item, double value) {
        return value + item.getAmount() * weight;
    }
}
