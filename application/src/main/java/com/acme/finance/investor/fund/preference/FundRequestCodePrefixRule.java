package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FundRequestCodePrefixRule(String prefix) implements FundRequestRule {
    @Override
    public List<String> check(FundRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
