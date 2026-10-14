package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public record TieredCovenantClaimRequiredCodeRule(String message) implements TieredCovenantClaimRule {
    @Override
    public List<String> check(TieredCovenantClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
