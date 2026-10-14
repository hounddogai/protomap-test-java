package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.ArrayList;
import java.util.List;

public record BankStatementGroupRequiredLabelRule(String message) implements BankStatementGroupRule {
    @Override
    public List<String> check(BankStatementGroup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
