package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.ArrayList;
import java.util.List;

public record ManualBankStatementRollupRequiredExternalRefRule(
        String message) implements ManualBankStatementRollupRule {
    @Override
    public List<String> check(ManualBankStatementRollup item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
