package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualDeferralForecastCodePrefixRule(String prefix) implements ManualDeferralForecastRule {
    @Override
    public List<String> check(ManualDeferralForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
