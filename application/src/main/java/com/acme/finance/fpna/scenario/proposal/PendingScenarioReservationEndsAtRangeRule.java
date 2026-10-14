package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public record PendingScenarioReservationEndsAtRangeRule(int min, int max) implements PendingScenarioReservationRule {
    @Override
    public List<String> check(PendingScenarioReservation item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
