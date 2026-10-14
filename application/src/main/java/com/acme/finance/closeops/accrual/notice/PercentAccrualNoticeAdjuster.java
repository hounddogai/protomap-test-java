package com.acme.finance.closeops.accrual.notice;

public record PercentAccrualNoticeAdjuster(double percent) implements AccrualNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
