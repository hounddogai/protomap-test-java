package com.acme.finance.investor.fund.agreement;

public record MinimumFundAgreementAdjuster(double minimum) implements FundAgreementModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
