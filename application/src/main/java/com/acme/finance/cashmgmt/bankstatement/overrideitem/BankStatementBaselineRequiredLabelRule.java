package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record BankStatementBaselineRequiredLabelRule(String message) implements BankStatementBaselineRule {
    @Override
    public List<String> check(BankStatementBaseline item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
