package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanPolicyFloorValueRangeRule(double min, double max) implements HeadcountPlanPolicyRule {
    @Override
    public List<String> check(HeadcountPlanPolicy item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
