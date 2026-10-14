package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundAgreementAdjuster(double step) implements FundAgreementModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
