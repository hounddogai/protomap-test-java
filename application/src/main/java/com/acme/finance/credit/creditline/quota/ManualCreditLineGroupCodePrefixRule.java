package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualCreditLineGroupCodePrefixRule(String prefix) implements ManualCreditLineGroupRule {
    @Override
    public List<String> check(ManualCreditLineGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
