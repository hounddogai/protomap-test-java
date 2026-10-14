package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public record PendingScenarioReservationLabelLengthRule(int maxLength) implements PendingScenarioReservationRule {
    @Override
    public List<String> check(PendingScenarioReservation item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
