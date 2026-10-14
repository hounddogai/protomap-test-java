package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseRollupRequiredInvoiceRefRule(String message) implements PeriodCloseRollupRule {
    @Override
    public List<String> check(PeriodCloseRollup item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
