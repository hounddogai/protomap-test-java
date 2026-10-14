package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.List;

public record StrictBankStatementClaimNameLengthRule(int maxLength) implements StrictBankStatementClaimRule {
    @Override
    public List<String> check(StrictBankStatementClaim item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
