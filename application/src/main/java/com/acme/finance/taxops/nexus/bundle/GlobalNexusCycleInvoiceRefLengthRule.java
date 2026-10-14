package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusCycleInvoiceRefLengthRule(int maxLength) implements GlobalNexusCycleRule {
    @Override
    public List<String> check(GlobalNexusCycle item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
