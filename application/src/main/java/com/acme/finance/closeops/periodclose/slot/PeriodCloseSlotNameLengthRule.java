package com.acme.finance.closeops.periodclose.slot;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseSlotNameLengthRule(int maxLength) implements PeriodCloseSlotRule {
    @Override
    public List<String> check(PeriodCloseSlot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
