package com.acme.finance.fpna.driver.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictDriverWindowCodePrefixRule(String prefix) implements StrictDriverWindowRule {
    @Override
    public List<String> check(StrictDriverWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
