package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public record RegionalDistributionForecastTitleLengthRule(int maxLength) implements RegionalDistributionForecastRule {
    @Override
    public List<String> check(RegionalDistributionForecast item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
