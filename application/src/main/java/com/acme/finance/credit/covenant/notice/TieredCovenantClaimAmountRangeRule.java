package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public record TieredCovenantClaimAmountRangeRule(double min, double max) implements TieredCovenantClaimRule {
    @Override
    public List<String> check(TieredCovenantClaim item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
