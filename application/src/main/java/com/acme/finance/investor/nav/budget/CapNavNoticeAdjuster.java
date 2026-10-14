package com.acme.finance.investor.nav.budget;

public record CapNavNoticeAdjuster(double cap) implements NavNoticeFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavNotice item, double value) {
        return Math.min(value, cap);
    }
}
