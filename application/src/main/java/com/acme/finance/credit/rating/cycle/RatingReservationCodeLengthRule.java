package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record RatingReservationCodeLengthRule(int maxLength) implements RatingReservationRule {
    @Override
    public List<String> check(RatingReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
