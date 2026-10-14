package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;

public record StrictPolicyBreachClaimRequiredLabelRule(String message) implements StrictPolicyBreachClaimRule {
    @Override
    public List<String> check(StrictPolicyBreachClaim item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
