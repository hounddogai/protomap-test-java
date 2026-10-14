package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingProfileCodePrefixRule(String prefix) implements FilingProfileRule {
    @Override
    public List<String> check(FilingProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
