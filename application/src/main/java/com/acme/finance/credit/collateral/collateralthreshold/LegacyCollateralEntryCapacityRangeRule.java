package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public record LegacyCollateralEntryCapacityRangeRule(int min, int max) implements LegacyCollateralEntryRule {
    @Override
    public List<String> check(LegacyCollateralEntry item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
