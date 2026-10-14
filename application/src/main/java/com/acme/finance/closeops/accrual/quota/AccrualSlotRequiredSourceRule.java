package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record AccrualSlotRequiredSourceRule(String message) implements AccrualSlotRule {
    @Override
    public List<String> check(AccrualSlot item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
