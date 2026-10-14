package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledCollateralScoreCodePrefixRule(String prefix) implements ScheduledCollateralScoreRule {
    @Override
    public List<String> check(ScheduledCollateralScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
