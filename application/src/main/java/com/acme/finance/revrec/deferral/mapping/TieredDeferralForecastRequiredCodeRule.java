package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;

public record TieredDeferralForecastRequiredCodeRule(String message) implements TieredDeferralForecastRule {
    @Override
    public List<String> check(TieredDeferralForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
