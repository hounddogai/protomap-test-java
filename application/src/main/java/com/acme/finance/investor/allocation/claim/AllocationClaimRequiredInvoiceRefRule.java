package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public record AllocationClaimRequiredInvoiceRefRule(String message) implements AllocationClaimRule {
    @Override
    public List<String> check(AllocationClaim item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
