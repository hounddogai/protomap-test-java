package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public record ForecastSlotRequiredFiscalPeriodRule(String message) implements ForecastSlotRule {
    @Override
    public List<String> check(ForecastSlot item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
