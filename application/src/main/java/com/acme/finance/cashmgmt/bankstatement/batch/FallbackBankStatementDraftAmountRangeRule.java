package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementDraftAmountRangeRule(
        double min,
        double max) implements FallbackBankStatementDraftRule {
    @Override
    public List<String> check(FallbackBankStatementDraft item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
