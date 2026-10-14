package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record LenientContractReservationCapacityRangeRule(int min, int max) implements LenientContractReservationRule {
    @Override
    public List<String> check(LenientContractReservation item) {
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
