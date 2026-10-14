package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnForecastCostCenterLengthRule(
        int maxLength) implements StrictStatutoryReturnForecastRule {
    @Override
    public List<String> check(StrictStatutoryReturnForecast item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
