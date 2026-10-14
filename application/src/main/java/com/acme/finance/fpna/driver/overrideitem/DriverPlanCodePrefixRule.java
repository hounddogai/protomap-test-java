package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DriverPlanCodePrefixRule(String prefix) implements DriverPlanRule {
    @Override
    public List<String> check(DriverPlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
