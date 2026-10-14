package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryForecastAgreementCodePrefixRule(String prefix) implements PrimaryForecastAgreementRule {
    @Override
    public List<String> check(PrimaryForecastAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
