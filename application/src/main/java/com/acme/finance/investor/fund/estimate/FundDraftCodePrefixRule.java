package com.acme.finance.investor.fund.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FundDraftCodePrefixRule(String prefix) implements FundDraftRule {
    @Override
    public List<String> check(FundDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
