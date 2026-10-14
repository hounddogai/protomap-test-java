package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionRuleRequiredCodeRule(String message) implements PlanVersionRuleRule {
    @Override
    public List<String> check(PlanVersionRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
