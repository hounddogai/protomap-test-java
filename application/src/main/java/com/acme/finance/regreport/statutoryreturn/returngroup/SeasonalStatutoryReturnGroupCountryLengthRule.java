package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnGroupCountryLengthRule(int maxLength) implements SeasonalStatutoryReturnGroupRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnGroup item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
