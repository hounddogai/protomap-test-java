package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationNoticeCodePrefixRule(String prefix) implements AllocationNoticeRule {
    @Override
    public List<String> check(AllocationNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
