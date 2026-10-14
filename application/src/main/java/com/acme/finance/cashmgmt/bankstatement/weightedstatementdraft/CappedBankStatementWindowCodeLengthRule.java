package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public record CappedBankStatementWindowCodeLengthRule(int maxLength) implements CappedBankStatementWindowRule {
    @Override
    public List<String> check(CappedBankStatementWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
