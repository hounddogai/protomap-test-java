package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record BankStatementOverrideRequiredCostCenterRule(String message) implements BankStatementOverrideRule {
    @Override
    public List<String> check(BankStatementOverride item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
