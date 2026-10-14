package com.acme.finance.credit.collateral.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCollateralCycleRequiredLabelRule(String message) implements SeasonalCollateralCycleRule {
    @Override
    public List<String> check(SeasonalCollateralCycle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
