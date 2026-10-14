package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachLedgerTimezoneLengthRule(int maxLength) implements LimitBreachLedgerRule {
    @Override
    public List<String> check(LimitBreachLedger item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
