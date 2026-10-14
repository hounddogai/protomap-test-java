package com.acme.finance.credit.covenant.notice;

public record CapSeasonalCovenantNoticeAdjuster(double cap) implements SeasonalCovenantNoticeStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalCovenantNotice item, double value) {
        return Math.min(value, cap);
    }
}
