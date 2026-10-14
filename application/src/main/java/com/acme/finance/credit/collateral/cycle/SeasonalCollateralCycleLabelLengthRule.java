package com.acme.finance.credit.collateral.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCollateralCycleLabelLengthRule(int maxLength) implements SeasonalCollateralCycleRule {
    @Override
    public List<String> check(SeasonalCollateralCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
