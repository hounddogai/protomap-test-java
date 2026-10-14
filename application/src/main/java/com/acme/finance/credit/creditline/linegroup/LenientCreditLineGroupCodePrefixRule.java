package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientCreditLineGroupCodePrefixRule(String prefix) implements LenientCreditLineGroupRule {
    @Override
    public List<String> check(LenientCreditLineGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
