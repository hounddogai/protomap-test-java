package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ExposureSlotCodePrefixRule(String prefix) implements ExposureSlotRule {
    @Override
    public List<String> check(ExposureSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
