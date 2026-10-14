package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public record ForecastSlotRequiredChecksumRule(String message) implements ForecastSlotRule {
    @Override
    public List<String> check(ForecastSlot item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
