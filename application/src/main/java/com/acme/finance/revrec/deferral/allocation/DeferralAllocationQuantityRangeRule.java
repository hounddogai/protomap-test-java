package com.acme.finance.revrec.deferral.allocation;

import java.util.ArrayList;
import java.util.List;

public record DeferralAllocationQuantityRangeRule(int min, int max) implements DeferralAllocationRule {
    @Override
    public List<String> check(DeferralAllocation item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
