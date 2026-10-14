package com.acme.finance.leasing.remeasurement.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RemeasurementSlotCodePrefixRule(String prefix) implements RemeasurementSlotRule {
    @Override
    public List<String> check(RemeasurementSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
