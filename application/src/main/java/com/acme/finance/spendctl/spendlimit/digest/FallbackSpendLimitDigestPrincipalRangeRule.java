package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public record FallbackSpendLimitDigestPrincipalRangeRule(
        double min,
        double max) implements FallbackSpendLimitDigestRule {
    @Override
    public List<String> check(FallbackSpendLimitDigest item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
