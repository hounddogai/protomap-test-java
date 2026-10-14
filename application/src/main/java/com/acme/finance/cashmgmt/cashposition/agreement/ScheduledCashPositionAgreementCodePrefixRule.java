package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledCashPositionAgreementCodePrefixRule(
        String prefix) implements ScheduledCashPositionAgreementRule {
    @Override
    public List<String> check(ScheduledCashPositionAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
