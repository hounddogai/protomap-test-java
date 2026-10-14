package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.List;

public record PendingBankStatementEstimateNameLengthRule(int maxLength) implements PendingBankStatementEstimateRule {
    @Override
    public List<String> check(PendingBankStatementEstimate item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
