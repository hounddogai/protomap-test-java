package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record WithholdingPolicyCostRangeRule(double min, double max) implements WithholdingPolicyRule {
    @Override
    public List<String> check(WithholdingPolicy item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
