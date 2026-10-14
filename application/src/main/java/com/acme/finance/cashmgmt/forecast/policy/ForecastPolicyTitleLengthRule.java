package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.List;

public record ForecastPolicyTitleLengthRule(int maxLength) implements ForecastPolicyRule {
    @Override
    public List<String> check(ForecastPolicy item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
