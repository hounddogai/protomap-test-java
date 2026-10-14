package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.ArrayList;
import java.util.List;

public record BankStatementRecordRequiredCodeRule(String message) implements BankStatementRecordRule {
    @Override
    public List<String> check(BankStatementRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
