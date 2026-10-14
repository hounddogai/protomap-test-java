package com.acme.finance.credit.collateral.collateralbundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyCollateralRequestVersionRangeRule(int min, int max) implements LegacyCollateralRequestRule {
    @Override
    public List<String> check(LegacyCollateralRequest item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
