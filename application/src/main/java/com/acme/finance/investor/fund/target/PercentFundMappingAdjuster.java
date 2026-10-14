package com.acme.finance.investor.fund.target;

public record PercentFundMappingAdjuster(double percent) implements FundMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
