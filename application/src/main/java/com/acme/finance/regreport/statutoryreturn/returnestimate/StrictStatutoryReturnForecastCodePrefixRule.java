package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictStatutoryReturnForecastCodePrefixRule(String prefix) implements StrictStatutoryReturnForecastRule {
    @Override
    public List<String> check(StrictStatutoryReturnForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
