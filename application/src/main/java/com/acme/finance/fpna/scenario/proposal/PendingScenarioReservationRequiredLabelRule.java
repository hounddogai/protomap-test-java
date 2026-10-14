package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public record PendingScenarioReservationRequiredLabelRule(String message) implements PendingScenarioReservationRule {
    @Override
    public List<String> check(PendingScenarioReservation item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
