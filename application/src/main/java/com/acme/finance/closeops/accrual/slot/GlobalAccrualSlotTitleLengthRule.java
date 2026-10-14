package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record GlobalAccrualSlotTitleLengthRule(int maxLength) implements GlobalAccrualSlotRule {
    @Override
    public List<String> check(GlobalAccrualSlot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
