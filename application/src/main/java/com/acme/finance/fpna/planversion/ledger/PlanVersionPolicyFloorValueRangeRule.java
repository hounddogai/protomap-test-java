package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionPolicyFloorValueRangeRule(double min, double max) implements PlanVersionPolicyRule {
    @Override
    public List<String> check(PlanVersionPolicy item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
