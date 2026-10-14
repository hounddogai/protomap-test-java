package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record FallbackCollateralPlanRequiredTimezoneRule(String message) implements FallbackCollateralPlanRule {
    @Override
    public List<String> check(FallbackCollateralPlan item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
