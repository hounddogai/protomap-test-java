package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record GlobalAccrualSlotRequiredTitleRule(String message) implements GlobalAccrualSlotRule {
    @Override
    public List<String> check(GlobalAccrualSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
