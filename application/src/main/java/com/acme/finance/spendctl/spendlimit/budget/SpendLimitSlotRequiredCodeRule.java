package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitSlotRequiredCodeRule(String message) implements SpendLimitSlotRule {
    @Override
    public List<String> check(SpendLimitSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
