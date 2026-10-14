package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record FallbackCollateralPlanTimezoneLengthRule(int maxLength) implements FallbackCollateralPlanRule {
    @Override
    public List<String> check(FallbackCollateralPlan item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
