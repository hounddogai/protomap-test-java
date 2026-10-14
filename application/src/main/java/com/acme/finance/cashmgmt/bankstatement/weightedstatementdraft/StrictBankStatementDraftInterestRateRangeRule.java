package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public record StrictBankStatementDraftInterestRateRangeRule(
        double min,
        double max) implements StrictBankStatementDraftRule {
    @Override
    public List<String> check(StrictBankStatementDraft item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
