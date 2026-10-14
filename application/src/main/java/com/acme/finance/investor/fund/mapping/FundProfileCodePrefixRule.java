package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FundProfileCodePrefixRule(String prefix) implements FundProfileRule {
    @Override
    public List<String> check(FundProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
