package com.acme.finance.credit.collateral.collateralbundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyCollateralRequestRequiredNameRule(String message) implements LegacyCollateralRequestRule {
    @Override
    public List<String> check(LegacyCollateralRequest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
