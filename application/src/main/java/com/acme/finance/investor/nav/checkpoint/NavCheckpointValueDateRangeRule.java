package com.acme.finance.investor.nav.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record NavCheckpointValueDateRangeRule(int min, int max) implements NavCheckpointRule {
    @Override
    public List<String> check(NavCheckpoint item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
