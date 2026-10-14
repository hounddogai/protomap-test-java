package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public record TieredCollateralTargetGraceDaysRangeRule(int min, int max) implements TieredCollateralTargetRule {
    @Override
    public List<String> check(TieredCollateralTarget item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
