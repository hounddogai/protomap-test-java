package com.acme.finance.investor.fund.claim;

public record PercentFundNoticeAdjuster(double percent) implements FundNoticeStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
