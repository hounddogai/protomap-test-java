package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public record CappedPolicyBreachClaimRequiredCurrencyRule(String message) implements CappedPolicyBreachClaimRule {
    @Override
    public List<String> check(CappedPolicyBreachClaim item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
