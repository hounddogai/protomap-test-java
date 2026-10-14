package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public record StrictBankStatementDraftMinimumRangeRule(double min, double max) implements StrictBankStatementDraftRule {
    @Override
    public List<String> check(StrictBankStatementDraft item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
