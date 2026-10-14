package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;

public record FilingProfileUnitLengthRule(int maxLength) implements FilingProfileRule {
    @Override
    public List<String> check(FilingProfile item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
