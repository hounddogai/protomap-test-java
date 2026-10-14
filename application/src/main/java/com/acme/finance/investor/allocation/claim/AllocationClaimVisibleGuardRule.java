package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public record AllocationClaimVisibleGuardRule(double limit) implements AllocationClaimRule {
    @Override
    public List<String> check(AllocationClaim item) {
        if (item.isVisible() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while visible", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
