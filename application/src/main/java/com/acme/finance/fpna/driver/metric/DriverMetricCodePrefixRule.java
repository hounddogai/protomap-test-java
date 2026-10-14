package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DriverMetricCodePrefixRule(String prefix) implements DriverMetricRule {
    @Override
    public List<String> check(DriverMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
