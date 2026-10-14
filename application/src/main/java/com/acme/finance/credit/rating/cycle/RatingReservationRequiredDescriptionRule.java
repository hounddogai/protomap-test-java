package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record RatingReservationRequiredDescriptionRule(String message) implements RatingReservationRule {
    @Override
    public List<String> check(RatingReservation item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
