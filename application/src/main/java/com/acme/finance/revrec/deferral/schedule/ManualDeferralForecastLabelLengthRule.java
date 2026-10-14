package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public record ManualDeferralForecastLabelLengthRule(int maxLength) implements ManualDeferralForecastRule {
    @Override
    public List<String> check(ManualDeferralForecast item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
