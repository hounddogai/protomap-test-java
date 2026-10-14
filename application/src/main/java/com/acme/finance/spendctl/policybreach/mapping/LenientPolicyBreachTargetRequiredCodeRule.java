package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public record LenientPolicyBreachTargetRequiredCodeRule(String message) implements LenientPolicyBreachTargetRule {
    @Override
    public List<String> check(LenientPolicyBreachTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
