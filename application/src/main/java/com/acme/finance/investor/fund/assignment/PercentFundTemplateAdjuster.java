package com.acme.finance.investor.fund.assignment;

public record PercentFundTemplateAdjuster(double percent) implements FundTemplateStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
