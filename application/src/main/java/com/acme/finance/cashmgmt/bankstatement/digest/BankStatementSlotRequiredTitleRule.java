package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.List;

public record BankStatementSlotRequiredTitleRule(String message) implements BankStatementSlotRule {
    @Override
    public List<String> check(BankStatementSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
