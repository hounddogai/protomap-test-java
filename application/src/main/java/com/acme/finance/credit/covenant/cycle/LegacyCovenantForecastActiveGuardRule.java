package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public record LegacyCovenantForecastActiveGuardRule(double limit) implements LegacyCovenantForecastRule {
    @Override
    public List<String> check(LegacyCovenantForecast item) {
        if (item.isActive() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while active", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
