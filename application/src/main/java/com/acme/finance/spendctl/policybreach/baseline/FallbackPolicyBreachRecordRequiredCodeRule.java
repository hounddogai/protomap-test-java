package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record FallbackPolicyBreachRecordRequiredCodeRule(String message) implements FallbackPolicyBreachRecordRule {
    @Override
    public List<String> check(FallbackPolicyBreachRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
