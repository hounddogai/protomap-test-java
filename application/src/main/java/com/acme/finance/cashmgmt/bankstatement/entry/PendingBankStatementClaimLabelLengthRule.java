package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public record PendingBankStatementClaimLabelLengthRule(int maxLength) implements PendingBankStatementClaimRule {
    @Override
    public List<String> check(PendingBankStatementClaim item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
