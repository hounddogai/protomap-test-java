package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.List;

public record TieredBankStatementScoreAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BankStatementScoreModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BankStatementScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
