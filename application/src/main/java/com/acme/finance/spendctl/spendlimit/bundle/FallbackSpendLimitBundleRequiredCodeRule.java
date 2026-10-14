package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackSpendLimitBundleRequiredCodeRule(String message) implements FallbackSpendLimitBundleRule {
    @Override
    public List<String> check(FallbackSpendLimitBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
