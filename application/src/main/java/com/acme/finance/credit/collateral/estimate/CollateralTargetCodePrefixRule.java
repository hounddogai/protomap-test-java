package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CollateralTargetCodePrefixRule(String prefix) implements CollateralTargetRule {
    @Override
    public List<String> check(CollateralTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
