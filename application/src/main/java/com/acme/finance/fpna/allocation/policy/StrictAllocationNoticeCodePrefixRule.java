package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictAllocationNoticeCodePrefixRule(String prefix) implements StrictAllocationNoticeRule {
    @Override
    public List<String> check(StrictAllocationNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
