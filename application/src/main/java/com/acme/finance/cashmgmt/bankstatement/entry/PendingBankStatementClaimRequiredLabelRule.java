package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public record PendingBankStatementClaimRequiredLabelRule(String message) implements PendingBankStatementClaimRule {
    @Override
    public List<String> check(PendingBankStatementClaim item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
