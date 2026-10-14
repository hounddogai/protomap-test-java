package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultPaymentScheduleBudgetCodePrefixRule(String prefix) implements DefaultPaymentScheduleBudgetRule {
    @Override
    public List<String> check(DefaultPaymentScheduleBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
