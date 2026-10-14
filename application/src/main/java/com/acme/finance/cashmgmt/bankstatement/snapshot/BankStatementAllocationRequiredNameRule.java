package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public record BankStatementAllocationRequiredNameRule(String message) implements BankStatementAllocationRule {
    @Override
    public List<String> check(BankStatementAllocation item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
