package com.acme.finance.credit.covenant.notice;

public record SeasonalCovenantNoticeBookingDateOffsetAdjuster(double weight) implements SeasonalCovenantNoticeStep {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(SeasonalCovenantNotice item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
