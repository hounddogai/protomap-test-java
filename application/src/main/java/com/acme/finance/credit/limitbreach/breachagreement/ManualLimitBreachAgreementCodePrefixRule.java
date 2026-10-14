package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualLimitBreachAgreementCodePrefixRule(String prefix) implements ManualLimitBreachAgreementRule {
    @Override
    public List<String> check(ManualLimitBreachAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
