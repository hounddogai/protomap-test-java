package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallPolicyRequiredLabelRule(String message) implements CapitalCallPolicyRule {
    @Override
    public List<String> check(CapitalCallPolicy item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
