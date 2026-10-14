package com.acme.finance.investor.capitalcall.manifest;

public record CapitalCallNoticeBatchSizeOffsetAdjuster(double weight) implements CapitalCallNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(CapitalCallNotice item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
