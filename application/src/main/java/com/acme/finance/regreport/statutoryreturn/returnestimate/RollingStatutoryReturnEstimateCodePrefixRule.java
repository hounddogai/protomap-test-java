package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingStatutoryReturnEstimateCodePrefixRule(
        String prefix) implements RollingStatutoryReturnEstimateRule {
    @Override
    public List<String> check(RollingStatutoryReturnEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
