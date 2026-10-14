package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record GlobalAccrualSlotRequiredCodeRule(String message) implements GlobalAccrualSlotRule {
    @Override
    public List<String> check(GlobalAccrualSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
