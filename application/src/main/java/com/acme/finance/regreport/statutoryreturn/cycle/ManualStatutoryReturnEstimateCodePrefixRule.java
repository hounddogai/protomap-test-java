package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualStatutoryReturnEstimateCodePrefixRule(String prefix) implements ManualStatutoryReturnEstimateRule {
    @Override
    public List<String> check(ManualStatutoryReturnEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
