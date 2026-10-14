package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedPlanVersionItemCodePrefixRule(String prefix) implements CappedPlanVersionItemRule {
    @Override
    public List<String> check(CappedPlanVersionItem item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
