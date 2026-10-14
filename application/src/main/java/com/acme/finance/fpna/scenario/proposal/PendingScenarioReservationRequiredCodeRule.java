package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public record PendingScenarioReservationRequiredCodeRule(String message) implements PendingScenarioReservationRule {
    @Override
    public List<String> check(PendingScenarioReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
