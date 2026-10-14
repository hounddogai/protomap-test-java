package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionReservationCodeLengthRule(int maxLength) implements PlanVersionReservationRule {
    @Override
    public List<String> check(PlanVersionReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
