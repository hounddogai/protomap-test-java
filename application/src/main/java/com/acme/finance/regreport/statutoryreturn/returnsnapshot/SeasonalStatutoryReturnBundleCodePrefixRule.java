package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalStatutoryReturnBundleCodePrefixRule(String prefix) implements SeasonalStatutoryReturnBundleRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
