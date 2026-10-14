package com.acme.finance.taxops.nexus.metric;

import java.util.ArrayList;
import java.util.List;

public record NexusReservationUnitLengthRule(int maxLength) implements NexusReservationRule {
    @Override
    public List<String> check(NexusReservation item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
