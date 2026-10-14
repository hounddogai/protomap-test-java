package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record LenientContractReservationEndsAtRangeRule(int min, int max) implements LenientContractReservationRule {
    @Override
    public List<String> check(LenientContractReservation item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
