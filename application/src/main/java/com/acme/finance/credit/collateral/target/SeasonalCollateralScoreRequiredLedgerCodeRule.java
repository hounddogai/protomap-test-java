package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCollateralScoreRequiredLedgerCodeRule(String message) implements SeasonalCollateralScoreRule {
    @Override
    public List<String> check(SeasonalCollateralScore item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
