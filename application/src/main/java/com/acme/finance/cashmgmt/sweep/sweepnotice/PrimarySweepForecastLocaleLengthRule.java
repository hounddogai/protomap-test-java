package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepForecastLocaleLengthRule(int maxLength) implements PrimarySweepForecastRule {
    @Override
    public List<String> check(PrimarySweepForecast item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
