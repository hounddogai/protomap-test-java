package com.acme.finance.credit.collateral.collateralbundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyCollateralRequestCodePrefixRule(String prefix) implements LegacyCollateralRequestRule {
    @Override
    public List<String> check(LegacyCollateralRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
