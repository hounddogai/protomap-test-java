package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record NavForecastWindowDaysRangeRule(int min, int max) implements NavForecastRule {
    @Override
    public List<String> check(NavForecast item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
