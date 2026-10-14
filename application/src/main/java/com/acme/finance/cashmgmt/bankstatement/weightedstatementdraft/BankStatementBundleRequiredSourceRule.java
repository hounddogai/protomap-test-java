package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public record BankStatementBundleRequiredSourceRule(String message) implements BankStatementBundleRule {
    @Override
    public List<String> check(BankStatementBundle item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
