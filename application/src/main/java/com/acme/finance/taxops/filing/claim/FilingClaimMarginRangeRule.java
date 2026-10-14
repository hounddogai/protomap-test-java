package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;

public record FilingClaimMarginRangeRule(double min, double max) implements FilingClaimRule {
    @Override
    public List<String> check(FilingClaim item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
