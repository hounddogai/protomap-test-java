package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public record FallbackCollateralThresholdRequiredTimezoneRule(
        String message) implements FallbackCollateralThresholdRule {
    @Override
    public List<String> check(FallbackCollateralThreshold item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
