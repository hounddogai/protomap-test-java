package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnForecastRequiredTitleRule(String message) implements StatutoryReturnForecastRule {
    @Override
    public List<String> check(StatutoryReturnForecast item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
