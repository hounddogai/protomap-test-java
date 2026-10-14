package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackDriverTargetCodePrefixRule(String prefix) implements FallbackDriverTargetRule {
    @Override
    public List<String> check(FallbackDriverTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
