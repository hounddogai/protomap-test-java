package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import java.util.ArrayList;
import java.util.List;

public record RollingBankStatementDraftValueDateRangeRule(int min, int max) implements RollingBankStatementDraftRule {
    @Override
    public List<String> check(RollingBankStatementDraft item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
