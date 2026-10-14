package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverWindowCountryLengthRule(int maxLength) implements TieredDriverWindowRule {
    @Override
    public List<String> check(TieredDriverWindow item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
