package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public record RegionalDistributionForecastContactEmailLengthRule(
        int maxLength) implements RegionalDistributionForecastRule {
    @Override
    public List<String> check(RegionalDistributionForecast item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
