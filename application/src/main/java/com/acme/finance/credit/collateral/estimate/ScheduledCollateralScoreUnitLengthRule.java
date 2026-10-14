package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCollateralScoreUnitLengthRule(int maxLength) implements ScheduledCollateralScoreRule {
    @Override
    public List<String> check(ScheduledCollateralScore item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
