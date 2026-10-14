package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public record ManualDeferralForecastRequiredCodeRule(String message) implements ManualDeferralForecastRule {
    @Override
    public List<String> check(ManualDeferralForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
