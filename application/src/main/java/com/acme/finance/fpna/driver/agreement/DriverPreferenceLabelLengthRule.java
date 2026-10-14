package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public record DriverPreferenceLabelLengthRule(int maxLength) implements DriverPreferenceRule {
    @Override
    public List<String> check(DriverPreference item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
