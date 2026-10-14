package com.acme.finance.investor.fund.preference;

public record PercentFundRequestAdjuster(double percent) implements FundRequestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
