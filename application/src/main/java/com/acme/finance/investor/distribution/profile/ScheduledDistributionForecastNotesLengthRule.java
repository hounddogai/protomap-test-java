package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public record ScheduledDistributionForecastNotesLengthRule(int maxLength) implements ScheduledDistributionForecastRule {
    @Override
    public List<String> check(ScheduledDistributionForecast item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
