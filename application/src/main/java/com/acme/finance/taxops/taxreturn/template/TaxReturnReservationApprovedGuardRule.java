package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnReservationApprovedGuardRule(int limit) implements TaxReturnReservationRule {
    @Override
    public List<String> check(TaxReturnReservation item) {
        if (item.isApproved() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while approved", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
