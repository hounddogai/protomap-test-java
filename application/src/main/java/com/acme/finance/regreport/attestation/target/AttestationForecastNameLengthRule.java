package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public record AttestationForecastNameLengthRule(int maxLength) implements AttestationForecastRule {
    @Override
    public List<String> check(AttestationForecast item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
