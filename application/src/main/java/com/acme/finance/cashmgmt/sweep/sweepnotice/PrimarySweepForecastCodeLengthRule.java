package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepForecastCodeLengthRule(int maxLength) implements PrimarySweepForecastRule {
    @Override
    public List<String> check(PrimarySweepForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
