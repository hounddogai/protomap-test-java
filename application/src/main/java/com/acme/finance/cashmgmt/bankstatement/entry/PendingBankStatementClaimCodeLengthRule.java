package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public record PendingBankStatementClaimCodeLengthRule(int maxLength) implements PendingBankStatementClaimRule {
    @Override
    public List<String> check(PendingBankStatementClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
