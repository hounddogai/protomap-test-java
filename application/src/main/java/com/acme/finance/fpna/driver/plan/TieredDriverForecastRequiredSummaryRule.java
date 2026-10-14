package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverForecastRequiredSummaryRule(String message) implements TieredDriverForecastRule {
    @Override
    public List<String> check(TieredDriverForecast item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
