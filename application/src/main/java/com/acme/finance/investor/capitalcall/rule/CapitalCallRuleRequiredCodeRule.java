package com.acme.finance.investor.capitalcall.rule;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallRuleRequiredCodeRule(String message) implements CapitalCallRuleRule {
    @Override
    public List<String> check(CapitalCallRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
