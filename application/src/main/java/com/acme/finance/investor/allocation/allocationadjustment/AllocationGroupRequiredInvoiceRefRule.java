package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record AllocationGroupRequiredInvoiceRefRule(String message) implements AllocationGroupRule {
    @Override
    public List<String> check(AllocationGroup item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
