package com.acme.finance.fpna.driver.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DriverRequestCodePrefixRule(String prefix) implements DriverRequestRule {
    @Override
    public List<String> check(DriverRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
