package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackSpendLimitBundleVersionRangeRule(int min, int max) implements FallbackSpendLimitBundleRule {
    @Override
    public List<String> check(FallbackSpendLimitBundle item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
