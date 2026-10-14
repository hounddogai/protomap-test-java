package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCollateralScoreEntityCodeLengthRule(int maxLength) implements SeasonalCollateralScoreRule {
    @Override
    public List<String> check(SeasonalCollateralScore item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
