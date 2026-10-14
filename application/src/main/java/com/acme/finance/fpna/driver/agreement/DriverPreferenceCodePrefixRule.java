package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DriverPreferenceCodePrefixRule(String prefix) implements DriverPreferenceRule {
    @Override
    public List<String> check(DriverPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
