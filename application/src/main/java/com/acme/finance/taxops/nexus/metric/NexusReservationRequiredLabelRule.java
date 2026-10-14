package com.acme.finance.taxops.nexus.metric;

import java.util.ArrayList;
import java.util.List;

public record NexusReservationRequiredLabelRule(String message) implements NexusReservationRule {
    @Override
    public List<String> check(NexusReservation item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
