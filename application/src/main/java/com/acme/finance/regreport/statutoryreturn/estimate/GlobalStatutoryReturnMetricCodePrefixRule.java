package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalStatutoryReturnMetricCodePrefixRule(String prefix) implements GlobalStatutoryReturnMetricRule {
    @Override
    public List<String> check(GlobalStatutoryReturnMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
