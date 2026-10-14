package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledPlanVersionRollupCodePrefixRule(String prefix) implements ScheduledPlanVersionRollupRule {
    @Override
    public List<String> check(ScheduledPlanVersionRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
