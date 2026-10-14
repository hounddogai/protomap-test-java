package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualValidationSlotCodePrefixRule(String prefix) implements ManualValidationSlotRule {
    @Override
    public List<String> check(ManualValidationSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
