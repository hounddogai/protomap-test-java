package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackSpendLimitBundleRequiredLabelRule(String message) implements FallbackSpendLimitBundleRule {
    @Override
    public List<String> check(FallbackSpendLimitBundle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
