package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnForecastApprovalLimitRangeRule(
        double min,
        double max) implements StatutoryReturnForecastRule {
    @Override
    public List<String> check(StatutoryReturnForecast item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
