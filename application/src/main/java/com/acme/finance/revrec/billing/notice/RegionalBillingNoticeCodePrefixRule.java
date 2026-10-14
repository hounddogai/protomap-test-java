package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalBillingNoticeCodePrefixRule(String prefix) implements RegionalBillingNoticeRule {
    @Override
    public List<String> check(RegionalBillingNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
