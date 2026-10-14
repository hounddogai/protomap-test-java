package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.List;

public record AccrualReservationCodeLengthRule(int maxLength) implements AccrualReservationRule {
    @Override
    public List<String> check(AccrualReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
