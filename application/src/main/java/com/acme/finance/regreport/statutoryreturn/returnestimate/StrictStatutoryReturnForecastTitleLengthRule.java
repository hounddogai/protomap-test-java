package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnForecastTitleLengthRule(int maxLength) implements StrictStatutoryReturnForecastRule {
    @Override
    public List<String> check(StrictStatutoryReturnForecast item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
