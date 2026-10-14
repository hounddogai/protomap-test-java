package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientFilingGroupCodePrefixRule(String prefix) implements LenientFilingGroupRule {
    @Override
    public List<String> check(LenientFilingGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
