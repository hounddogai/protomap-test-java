package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record AmortizationReservationVisibleGuardRule(double limit) implements AmortizationReservationRule {
    @Override
    public List<String> check(AmortizationReservation item) {
        if (item.isVisible() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while visible", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
