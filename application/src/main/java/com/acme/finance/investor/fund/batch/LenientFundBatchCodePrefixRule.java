package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientFundBatchCodePrefixRule(String prefix) implements LenientFundBatchRule {
    @Override
    public List<String> check(LenientFundBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
