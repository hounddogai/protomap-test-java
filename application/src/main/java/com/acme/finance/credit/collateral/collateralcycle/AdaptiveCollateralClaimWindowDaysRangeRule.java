package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCollateralClaimWindowDaysRangeRule(int min, int max) implements AdaptiveCollateralClaimRule {
    @Override
    public List<String> check(AdaptiveCollateralClaim item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
