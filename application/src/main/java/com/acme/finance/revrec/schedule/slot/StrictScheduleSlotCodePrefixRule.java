package com.acme.finance.revrec.schedule.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictScheduleSlotCodePrefixRule(String prefix) implements StrictScheduleSlotRule {
    @Override
    public List<String> check(StrictScheduleSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
