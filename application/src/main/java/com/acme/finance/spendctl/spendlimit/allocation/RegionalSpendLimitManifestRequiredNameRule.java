package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;

public record RegionalSpendLimitManifestRequiredNameRule(String message) implements RegionalSpendLimitManifestRule {
    @Override
    public List<String> check(RegionalSpendLimitManifest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
