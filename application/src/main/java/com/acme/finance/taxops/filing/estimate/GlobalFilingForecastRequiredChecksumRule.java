package com.acme.finance.taxops.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingForecastRequiredChecksumRule(String message) implements GlobalFilingForecastRule {
    @Override
    public List<String> check(GlobalFilingForecast item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
