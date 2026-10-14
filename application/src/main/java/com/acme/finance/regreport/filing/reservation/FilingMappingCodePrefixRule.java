package com.acme.finance.regreport.filing.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingMappingCodePrefixRule(String prefix) implements FilingMappingRule {
    @Override
    public List<String> check(FilingMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
