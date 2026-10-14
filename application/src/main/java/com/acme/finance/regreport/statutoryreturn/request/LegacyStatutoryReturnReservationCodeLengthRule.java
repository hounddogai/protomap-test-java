package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnReservationCodeLengthRule(
        int maxLength) implements LegacyStatutoryReturnReservationRule {
    @Override
    public List<String> check(LegacyStatutoryReturnReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
