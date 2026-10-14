package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalDriverMilestoneCodePrefixRule(String prefix) implements GlobalDriverMilestoneRule {
    @Override
    public List<String> check(GlobalDriverMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
