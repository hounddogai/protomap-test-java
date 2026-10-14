package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FundSummaryCodePrefixRule(String prefix) implements FundSummaryRule {
    @Override
    public List<String> check(FundSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
