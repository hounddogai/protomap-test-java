package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.List;

public record TieredBankStatementRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BankStatementRuleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BankStatementRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
