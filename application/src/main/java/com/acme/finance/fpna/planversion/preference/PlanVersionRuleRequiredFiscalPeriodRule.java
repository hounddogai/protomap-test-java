package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionRuleRequiredFiscalPeriodRule(String message) implements PlanVersionRuleRule {
    @Override
    public List<String> check(PlanVersionRule item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
