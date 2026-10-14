package com.acme.finance.investor.fund.recorditem;

public record PercentFundRecordAdjuster(double percent) implements FundRecordFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
