package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record CappedAmortizationReservationCapacityRangeRule(
        int min,
        int max) implements CappedAmortizationReservationRule {
    @Override
    public List<String> check(CappedAmortizationReservation item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
