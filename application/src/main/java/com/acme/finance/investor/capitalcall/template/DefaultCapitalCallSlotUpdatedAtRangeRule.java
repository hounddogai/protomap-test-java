package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record DefaultCapitalCallSlotUpdatedAtRangeRule(int min, int max) implements DefaultCapitalCallSlotRule {
    @Override
    public List<String> check(DefaultCapitalCallSlot item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
