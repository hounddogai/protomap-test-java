package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public record FundReservationCurrencyLengthRule(int maxLength) implements FundReservationRule {
    @Override
    public List<String> check(FundReservation item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
