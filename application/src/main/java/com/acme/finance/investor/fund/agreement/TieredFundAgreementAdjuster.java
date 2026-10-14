package com.acme.finance.investor.fund.agreement;

import java.util.List;

public record TieredFundAgreementAdjuster(List<Double> bounds, List<Double> rates) implements FundAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FundAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
