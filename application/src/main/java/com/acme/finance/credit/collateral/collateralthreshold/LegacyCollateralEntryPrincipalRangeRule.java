package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public record LegacyCollateralEntryPrincipalRangeRule(double min, double max) implements LegacyCollateralEntryRule {
    @Override
    public List<String> check(LegacyCollateralEntry item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
