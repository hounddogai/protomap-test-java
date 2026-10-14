package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledNavSlotCurrencyLengthRule(int maxLength) implements ScheduledNavSlotRule {
    @Override
    public List<String> check(ScheduledNavSlot item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
