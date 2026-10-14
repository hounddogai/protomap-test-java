package com.acme.finance.leasing.rightofuse.userollup;

public record RightOfUseQuotaRetriesOffsetAdjuster(double weight) implements RightOfUseQuotaFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(RightOfUseQuota item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
