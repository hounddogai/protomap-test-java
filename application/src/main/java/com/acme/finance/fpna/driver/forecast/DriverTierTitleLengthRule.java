package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;
import java.util.List;

public record DriverTierTitleLengthRule(int maxLength) implements DriverTierRule {
    @Override
    public List<String> check(DriverTier item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
