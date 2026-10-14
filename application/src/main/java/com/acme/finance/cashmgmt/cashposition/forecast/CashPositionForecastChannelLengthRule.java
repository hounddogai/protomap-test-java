package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.ArrayList;
import java.util.List;

public record CashPositionForecastChannelLengthRule(int maxLength) implements CashPositionForecastRule {
    @Override
    public List<String> check(CashPositionForecast item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
