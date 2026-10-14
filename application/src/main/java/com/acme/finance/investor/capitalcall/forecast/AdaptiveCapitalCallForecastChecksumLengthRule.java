package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallForecastChecksumLengthRule(int maxLength) implements AdaptiveCapitalCallForecastRule {
    @Override
    public List<String> check(AdaptiveCapitalCallForecast item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
