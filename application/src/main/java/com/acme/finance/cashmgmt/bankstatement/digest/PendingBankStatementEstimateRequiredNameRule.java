package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.List;

public record PendingBankStatementEstimateRequiredNameRule(String message) implements PendingBankStatementEstimateRule {
    @Override
    public List<String> check(PendingBankStatementEstimate item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
