package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceCheckpointAttemptsRangeRule(int min, int max) implements StandalonePriceCheckpointRule {
    @Override
    public List<String> check(StandalonePriceCheckpoint item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
