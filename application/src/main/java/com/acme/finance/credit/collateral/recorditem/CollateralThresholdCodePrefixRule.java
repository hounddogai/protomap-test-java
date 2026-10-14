package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CollateralThresholdCodePrefixRule(String prefix) implements CollateralThresholdRule {
    @Override
    public List<String> check(CollateralThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
