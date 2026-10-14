package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FundScoreCodePrefixRule(String prefix) implements FundScoreRule {
    @Override
    public List<String> check(FundScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
