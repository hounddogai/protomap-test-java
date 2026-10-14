package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public record BankStatementTierTitleLengthRule(int maxLength) implements BankStatementTierRule {
    @Override
    public List<String> check(BankStatementTier item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
