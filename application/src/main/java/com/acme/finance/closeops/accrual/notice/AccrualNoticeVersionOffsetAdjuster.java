package com.acme.finance.closeops.accrual.notice;

public record AccrualNoticeVersionOffsetAdjuster(double weight) implements AccrualNoticeFactor {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(AccrualNotice item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
