package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalCollateralScoreCodePrefixRule(String prefix) implements SeasonalCollateralScoreRule {
    @Override
    public List<String> check(SeasonalCollateralScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
