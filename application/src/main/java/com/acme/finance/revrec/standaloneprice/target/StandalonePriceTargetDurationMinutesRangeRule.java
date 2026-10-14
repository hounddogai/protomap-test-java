package com.acme.finance.revrec.standaloneprice.target;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceTargetDurationMinutesRangeRule(int min, int max) implements StandalonePriceTargetRule {
    @Override
    public List<String> check(StandalonePriceTarget item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
