package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalWithholdingBundleTenorDaysRangeRule(int min, int max) implements SeasonalWithholdingBundleRule {
    @Override
    public List<String> check(SeasonalWithholdingBundle item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
