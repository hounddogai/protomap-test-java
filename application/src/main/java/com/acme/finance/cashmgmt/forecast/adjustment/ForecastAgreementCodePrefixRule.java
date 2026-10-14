package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ForecastAgreementCodePrefixRule(String prefix) implements ForecastAgreementRule {
    @Override
    public List<String> check(ForecastAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
