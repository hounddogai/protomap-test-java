package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionOverrideRequiredPhoneRule(String message) implements TieredPlanVersionOverrideRule {
    @Override
    public List<String> check(TieredPlanVersionOverride item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
