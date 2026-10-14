package com.acme.finance.credit.collateral.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingCollateralThresholdCodePrefixRule(String prefix) implements PendingCollateralThresholdRule {
    @Override
    public List<String> check(PendingCollateralThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
