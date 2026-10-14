package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.List;

public record GlobalSweepSlotCurrencyLengthRule(int maxLength) implements GlobalSweepSlotRule {
    @Override
    public List<String> check(GlobalSweepSlot item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
