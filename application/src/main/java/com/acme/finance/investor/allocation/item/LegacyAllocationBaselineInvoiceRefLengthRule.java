package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationBaselineInvoiceRefLengthRule(int maxLength) implements LegacyAllocationBaselineRule {
    @Override
    public List<String> check(LegacyAllocationBaseline item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
