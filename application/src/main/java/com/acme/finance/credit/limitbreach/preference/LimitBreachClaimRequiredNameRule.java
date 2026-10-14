package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachClaimRequiredNameRule(String message) implements LimitBreachClaimRule {
    @Override
    public List<String> check(LimitBreachClaim item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
