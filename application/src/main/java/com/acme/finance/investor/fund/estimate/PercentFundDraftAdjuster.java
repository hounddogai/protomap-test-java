package com.acme.finance.investor.fund.estimate;

public record PercentFundDraftAdjuster(double percent) implements FundDraftModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
