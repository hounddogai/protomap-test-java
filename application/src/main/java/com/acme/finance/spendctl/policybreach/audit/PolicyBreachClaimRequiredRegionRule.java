package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachClaimRequiredRegionRule(String message) implements PolicyBreachClaimRule {
    @Override
    public List<String> check(PolicyBreachClaim item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
