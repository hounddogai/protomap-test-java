package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCollateralScoreRetriesRangeRule(int min, int max) implements SeasonalCollateralScoreRule {
    @Override
    public List<String> check(SeasonalCollateralScore item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
