package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachReservationApprovedGuardRule(int limit) implements PolicyBreachReservationRule {
    @Override
    public List<String> check(PolicyBreachReservation item) {
        if (item.isApproved() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("limit %s exceeds %s while approved", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
