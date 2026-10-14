package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationClaimDiscountRangeRule(double min, double max) implements ConsolidationClaimRule {
    @Override
    public List<String> check(ConsolidationClaim item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
