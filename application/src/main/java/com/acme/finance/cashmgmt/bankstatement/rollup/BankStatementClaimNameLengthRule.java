package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.ArrayList;
import java.util.List;

public record BankStatementClaimNameLengthRule(int maxLength) implements BankStatementClaimRule {
    @Override
    public List<String> check(BankStatementClaim item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
