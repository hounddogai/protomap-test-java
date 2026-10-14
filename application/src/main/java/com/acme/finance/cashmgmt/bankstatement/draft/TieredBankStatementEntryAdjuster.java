package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.List;

public record TieredBankStatementEntryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BankStatementEntryAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BankStatementEntry item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
