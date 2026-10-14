package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;

public record TieredDeferralForecastRequiredPhoneRule(String message) implements TieredDeferralForecastRule {
    @Override
    public List<String> check(TieredDeferralForecast item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
