package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionRuleRequiredUnitRule(String message) implements TieredPlanVersionRuleRule {
    @Override
    public List<String> check(TieredPlanVersionRule item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
