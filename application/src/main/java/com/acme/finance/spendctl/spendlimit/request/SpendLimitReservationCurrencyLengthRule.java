package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitReservationCurrencyLengthRule(int maxLength) implements SpendLimitReservationRule {
    @Override
    public List<String> check(SpendLimitReservation item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
