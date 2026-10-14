package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public record FallbackCollateralEstimateValueDateRangeRule(int min, int max) implements FallbackCollateralEstimateRule {
    @Override
    public List<String> check(FallbackCollateralEstimate item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
