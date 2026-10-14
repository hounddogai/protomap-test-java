package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ScenarioReservationRequiredTitleRule(String message) implements ScenarioReservationRule {
    @Override
    public List<String> check(ScenarioReservation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
