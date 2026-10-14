package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ForecastAdjustmentRequiredOwnerIdRule(String message) implements ForecastAdjustmentRule {
    @Override
    public List<String> check(ForecastAdjustment item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
