package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public record ForecastEntryActiveGuardRule(int limit) implements ForecastEntryRule {
    @Override
    public List<String> check(ForecastEntry item) {
        if (item.isActive() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while active", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
