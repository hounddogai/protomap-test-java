package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record DeferralAdjustmentCostRangeRule(double min, double max) implements DeferralAdjustmentRule {
    @Override
    public List<String> check(DeferralAdjustment item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
