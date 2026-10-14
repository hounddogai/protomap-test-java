package com.acme.finance.cashmgmt.forecast.budget;

import java.util.ArrayList;
import java.util.List;

public record BatchedForecastExceptionChecksumLengthRule(int maxLength) implements BatchedForecastExceptionRule {
    @Override
    public List<String> check(BatchedForecastException item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
