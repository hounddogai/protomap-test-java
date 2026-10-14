package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record RatingReservationTitleLengthRule(int maxLength) implements RatingReservationRule {
    @Override
    public List<String> check(RatingReservation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
