package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record GlobalCapitalCallSlotQuantityRangeRule(int min, int max) implements GlobalCapitalCallSlotRule {
    @Override
    public List<String> check(GlobalCapitalCallSlot item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
