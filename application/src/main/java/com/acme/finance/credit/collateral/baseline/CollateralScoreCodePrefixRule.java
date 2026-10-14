package com.acme.finance.credit.collateral.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CollateralScoreCodePrefixRule(String prefix) implements CollateralScoreRule {
    @Override
    public List<String> check(CollateralScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
