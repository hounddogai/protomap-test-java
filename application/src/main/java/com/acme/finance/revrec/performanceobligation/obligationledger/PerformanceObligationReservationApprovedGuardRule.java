package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationReservationApprovedGuardRule(
        double limit) implements PerformanceObligationReservationRule {
    @Override
    public List<String> check(PerformanceObligationReservation item) {
        if (item.isApproved() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while approved", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
