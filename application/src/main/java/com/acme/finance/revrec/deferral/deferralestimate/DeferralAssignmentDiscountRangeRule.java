package com.acme.finance.revrec.deferral.deferralestimate;

import java.util.ArrayList;
import java.util.List;

public record DeferralAssignmentDiscountRangeRule(double min, double max) implements DeferralAssignmentRule {
    @Override
    public List<String> check(DeferralAssignment item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
