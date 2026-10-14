package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepForecastNameLengthRule(int maxLength) implements PrimarySweepForecastRule {
    @Override
    public List<String> check(PrimarySweepForecast item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
