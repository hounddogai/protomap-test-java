package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DriverAllocationCodePrefixRule(String prefix) implements DriverAllocationRule {
    @Override
    public List<String> check(DriverAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
