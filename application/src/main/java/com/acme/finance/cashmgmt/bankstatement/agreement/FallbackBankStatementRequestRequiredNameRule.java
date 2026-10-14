package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementRequestRequiredNameRule(String message) implements FallbackBankStatementRequestRule {
    @Override
    public List<String> check(FallbackBankStatementRequest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
