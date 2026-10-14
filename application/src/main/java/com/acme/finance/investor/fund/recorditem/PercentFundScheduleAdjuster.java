package com.acme.finance.investor.fund.recorditem;

public record PercentFundScheduleAdjuster(double percent) implements FundScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
