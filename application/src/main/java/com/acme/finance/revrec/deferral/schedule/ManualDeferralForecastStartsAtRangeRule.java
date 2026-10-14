package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public record ManualDeferralForecastStartsAtRangeRule(int min, int max) implements ManualDeferralForecastRule {
    @Override
    public List<String> check(ManualDeferralForecast item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
