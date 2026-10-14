package com.acme.finance.cashmgmt.forecast.forecastreservation;

import java.util.ArrayList;
import java.util.List;

public record RollingForecastRecordChecksumLengthRule(int maxLength) implements RollingForecastRecordRule {
    @Override
    public List<String> check(RollingForecastRecord item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
