package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public record AttestationForecastBookingDateRangeRule(int min, int max) implements AttestationForecastRule {
    @Override
    public List<String> check(AttestationForecast item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
