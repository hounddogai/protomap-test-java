package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public record LegacyLimitBreachSlotLocaleLengthRule(int maxLength) implements LegacyLimitBreachSlotRule {
    @Override
    public List<String> check(LegacyLimitBreachSlot item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
