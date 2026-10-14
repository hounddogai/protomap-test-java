package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitForecastRequiredLabelRule(String message) implements SpendLimitForecastRule {
    @Override
    public List<String> check(SpendLimitForecast item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
