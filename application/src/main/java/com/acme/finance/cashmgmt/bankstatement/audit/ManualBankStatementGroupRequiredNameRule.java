package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public record ManualBankStatementGroupRequiredNameRule(String message) implements ManualBankStatementGroupRule {
    @Override
    public List<String> check(ManualBankStatementGroup item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
