package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AccrualAgreementCodePrefixRule(String prefix) implements AccrualAgreementRule {
    @Override
    public List<String> check(AccrualAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
