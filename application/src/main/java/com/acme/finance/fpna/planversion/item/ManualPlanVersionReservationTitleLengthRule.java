package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionReservationTitleLengthRule(int maxLength) implements ManualPlanVersionReservationRule {
    @Override
    public List<String> check(ManualPlanVersionReservation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
