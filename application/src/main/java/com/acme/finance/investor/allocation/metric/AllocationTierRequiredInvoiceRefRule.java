package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public record AllocationTierRequiredInvoiceRefRule(String message) implements AllocationTierRule {
    @Override
    public List<String> check(AllocationTier item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
