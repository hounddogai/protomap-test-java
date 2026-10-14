package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.List;

public record RenewalForecastNameLengthRule(int maxLength) implements RenewalForecastRule {
    @Override
    public List<String> check(RenewalForecast item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
