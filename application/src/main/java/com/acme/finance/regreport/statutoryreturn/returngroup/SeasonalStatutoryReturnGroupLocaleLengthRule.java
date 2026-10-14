package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnGroupLocaleLengthRule(int maxLength) implements SeasonalStatutoryReturnGroupRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnGroup item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
