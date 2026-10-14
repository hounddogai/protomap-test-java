package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public record BankStatementAuditRequiredTitleRule(String message) implements BankStatementAuditRule {
    @Override
    public List<String> check(BankStatementAudit item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
