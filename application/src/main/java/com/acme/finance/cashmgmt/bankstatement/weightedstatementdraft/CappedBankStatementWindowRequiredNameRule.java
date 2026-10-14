package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public record CappedBankStatementWindowRequiredNameRule(String message) implements CappedBankStatementWindowRule {
    @Override
    public List<String> check(CappedBankStatementWindow item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
