package com.acme.finance.credit.exposure.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ExposureOverrideCountryLengthRule(int maxLength) implements ExposureOverrideRule {
    @Override
    public List<String> check(ExposureOverride item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
