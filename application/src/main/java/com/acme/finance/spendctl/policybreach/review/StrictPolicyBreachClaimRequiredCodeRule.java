package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;

public record StrictPolicyBreachClaimRequiredCodeRule(String message) implements StrictPolicyBreachClaimRule {
    @Override
    public List<String> check(StrictPolicyBreachClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
