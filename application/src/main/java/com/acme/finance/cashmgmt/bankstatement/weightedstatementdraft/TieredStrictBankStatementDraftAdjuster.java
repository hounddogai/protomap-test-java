package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;

public record TieredStrictBankStatementDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictBankStatementDraftModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictBankStatementDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
