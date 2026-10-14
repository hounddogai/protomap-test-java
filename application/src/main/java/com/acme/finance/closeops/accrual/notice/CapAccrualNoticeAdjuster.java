package com.acme.finance.closeops.accrual.notice;

public record CapAccrualNoticeAdjuster(double cap) implements AccrualNoticeFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AccrualNotice item, double value) {
        return Math.min(value, cap);
    }
}
