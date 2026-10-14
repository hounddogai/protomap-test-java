package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record GlobalAccrualSlotCodeLengthRule(int maxLength) implements GlobalAccrualSlotRule {
    @Override
    public List<String> check(GlobalAccrualSlot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
