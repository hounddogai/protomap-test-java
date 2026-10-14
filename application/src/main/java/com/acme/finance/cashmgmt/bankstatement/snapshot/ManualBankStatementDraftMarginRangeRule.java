package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ManualBankStatementDraftMarginRangeRule(double min, double max) implements ManualBankStatementDraftRule {
    @Override
    public List<String> check(ManualBankStatementDraft item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
