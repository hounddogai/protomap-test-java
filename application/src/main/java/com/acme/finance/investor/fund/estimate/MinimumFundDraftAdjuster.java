package com.acme.finance.investor.fund.estimate;

public record MinimumFundDraftAdjuster(double minimum) implements FundDraftModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
