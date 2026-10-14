package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionPolicyFxRateRangeRule(double min, double max) implements PlanVersionPolicyRule {
    @Override
    public List<String> check(PlanVersionPolicy item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
