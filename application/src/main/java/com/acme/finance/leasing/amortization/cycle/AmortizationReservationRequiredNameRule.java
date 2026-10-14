package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record AmortizationReservationRequiredNameRule(String message) implements AmortizationReservationRule {
    @Override
    public List<String> check(AmortizationReservation item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
