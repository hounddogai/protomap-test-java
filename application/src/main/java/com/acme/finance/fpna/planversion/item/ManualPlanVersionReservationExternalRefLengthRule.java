package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionReservationExternalRefLengthRule(
        int maxLength) implements ManualPlanVersionReservationRule {
    @Override
    public List<String> check(ManualPlanVersionReservation item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
