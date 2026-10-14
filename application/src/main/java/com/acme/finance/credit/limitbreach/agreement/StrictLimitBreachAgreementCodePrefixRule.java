package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictLimitBreachAgreementCodePrefixRule(String prefix) implements StrictLimitBreachAgreementRule {
    @Override
    public List<String> check(StrictLimitBreachAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
