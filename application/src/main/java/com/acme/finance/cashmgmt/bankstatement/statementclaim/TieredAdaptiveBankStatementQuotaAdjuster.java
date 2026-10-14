package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.List;

public record TieredAdaptiveBankStatementQuotaAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveBankStatementQuotaModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveBankStatementQuota item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
