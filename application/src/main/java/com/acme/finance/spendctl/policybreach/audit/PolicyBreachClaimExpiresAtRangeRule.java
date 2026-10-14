package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachClaimExpiresAtRangeRule(int min, int max) implements PolicyBreachClaimRule {
    @Override
    public List<String> check(PolicyBreachClaim item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
