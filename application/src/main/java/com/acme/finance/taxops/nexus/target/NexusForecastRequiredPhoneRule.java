package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public record NexusForecastRequiredPhoneRule(String message) implements NexusForecastRule {
    @Override
    public List<String> check(NexusForecast item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
