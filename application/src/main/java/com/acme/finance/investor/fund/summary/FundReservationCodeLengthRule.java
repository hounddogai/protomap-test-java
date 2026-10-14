package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public record FundReservationCodeLengthRule(int maxLength) implements FundReservationRule {
    @Override
    public List<String> check(FundReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
