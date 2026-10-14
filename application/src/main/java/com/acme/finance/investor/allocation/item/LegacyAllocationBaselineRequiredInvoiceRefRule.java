package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationBaselineRequiredInvoiceRefRule(String message) implements LegacyAllocationBaselineRule {
    @Override
    public List<String> check(LegacyAllocationBaseline item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
