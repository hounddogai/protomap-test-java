package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.Map;

public record CategoryStrictBankStatementDraftAdjuster(
        Map<String, Double> factors) implements StrictBankStatementDraftModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(StrictBankStatementDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
