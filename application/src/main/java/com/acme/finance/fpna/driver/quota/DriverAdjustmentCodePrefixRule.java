package com.acme.finance.fpna.driver.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DriverAdjustmentCodePrefixRule(String prefix) implements DriverAdjustmentRule {
    @Override
    public List<String> check(DriverAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
