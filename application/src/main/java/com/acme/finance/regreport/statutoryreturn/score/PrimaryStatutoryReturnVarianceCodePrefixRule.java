package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryStatutoryReturnVarianceCodePrefixRule(
        String prefix) implements PrimaryStatutoryReturnVarianceRule {
    @Override
    public List<String> check(PrimaryStatutoryReturnVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
