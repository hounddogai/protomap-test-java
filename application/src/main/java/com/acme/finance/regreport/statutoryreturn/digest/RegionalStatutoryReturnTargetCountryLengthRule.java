package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public record RegionalStatutoryReturnTargetCountryLengthRule(
        int maxLength) implements RegionalStatutoryReturnTargetRule {
    @Override
    public List<String> check(RegionalStatutoryReturnTarget item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
