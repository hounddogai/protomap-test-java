package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitBundleRequiredTitleRule(String message) implements SpendLimitBundleRule {
    @Override
    public List<String> check(SpendLimitBundle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
