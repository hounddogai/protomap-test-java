package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public record DefaultSweepSlotTitleLengthRule(int maxLength) implements DefaultSweepSlotRule {
    @Override
    public List<String> check(DefaultSweepSlot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
