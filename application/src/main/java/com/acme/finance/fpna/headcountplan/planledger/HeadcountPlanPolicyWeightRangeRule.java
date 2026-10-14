package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanPolicyWeightRangeRule(double min, double max) implements HeadcountPlanPolicyRule {
    @Override
    public List<String> check(HeadcountPlanPolicy item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
