package com.acme.finance.taxops.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingForecastChecksumLengthRule(int maxLength) implements GlobalFilingForecastRule {
    @Override
    public List<String> check(GlobalFilingForecast item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
