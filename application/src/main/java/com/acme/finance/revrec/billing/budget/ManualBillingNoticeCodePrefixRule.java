package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualBillingNoticeCodePrefixRule(String prefix) implements ManualBillingNoticeRule {
    @Override
    public List<String> check(ManualBillingNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
