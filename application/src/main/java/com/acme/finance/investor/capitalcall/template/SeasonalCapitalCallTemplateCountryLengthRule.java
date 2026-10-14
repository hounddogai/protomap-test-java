package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCapitalCallTemplateCountryLengthRule(int maxLength) implements SeasonalCapitalCallTemplateRule {
    @Override
    public List<String> check(SeasonalCapitalCallTemplate item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
