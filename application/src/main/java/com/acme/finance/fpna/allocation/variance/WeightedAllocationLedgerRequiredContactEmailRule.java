package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record WeightedAllocationLedgerRequiredContactEmailRule(String message) implements WeightedAllocationLedgerRule {
    @Override
    public List<String> check(WeightedAllocationLedger item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
