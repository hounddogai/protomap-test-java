package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record AccrualSlotCategoryLengthRule(int maxLength) implements AccrualSlotRule {
    @Override
    public List<String> check(AccrualSlot item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
