package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.List;

public record TieredManualBankStatementGroupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualBankStatementGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualBankStatementGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
