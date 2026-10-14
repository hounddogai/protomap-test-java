package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCollateralScoreRequiredEntityCodeRule(String message) implements SeasonalCollateralScoreRule {
    @Override
    public List<String> check(SeasonalCollateralScore item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
