package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;
import java.util.List;

public record DriverTierRequiredCurrencyRule(String message) implements DriverTierRule {
    @Override
    public List<String> check(DriverTier item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
