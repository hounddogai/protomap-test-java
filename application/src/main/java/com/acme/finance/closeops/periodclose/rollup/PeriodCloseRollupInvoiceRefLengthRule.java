package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseRollupInvoiceRefLengthRule(int maxLength) implements PeriodCloseRollupRule {
    @Override
    public List<String> check(PeriodCloseRollup item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
