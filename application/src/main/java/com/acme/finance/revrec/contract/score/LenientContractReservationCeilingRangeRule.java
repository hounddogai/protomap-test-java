package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record LenientContractReservationCeilingRangeRule(
        double min,
        double max) implements LenientContractReservationRule {
    @Override
    public List<String> check(LenientContractReservation item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
