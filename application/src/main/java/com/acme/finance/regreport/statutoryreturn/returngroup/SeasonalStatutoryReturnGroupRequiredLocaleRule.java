package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnGroupRequiredLocaleRule(
        String message) implements SeasonalStatutoryReturnGroupRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnGroup item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
