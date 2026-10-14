package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public record RollingSweepForecastArchivedGuardRule(double limit) implements RollingSweepForecastRule {
    @Override
    public List<String> check(RollingSweepForecast item) {
        if (item.isArchived() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while archived", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
