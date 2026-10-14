package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachMappingInvoiceRefLengthRule(int maxLength) implements PolicyBreachMappingRule {
    @Override
    public List<String> check(PolicyBreachMapping item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
