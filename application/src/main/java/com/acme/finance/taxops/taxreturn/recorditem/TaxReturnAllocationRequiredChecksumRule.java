package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnAllocationRequiredChecksumRule(String message) implements TaxReturnAllocationRule {
    @Override
    public List<String> check(TaxReturnAllocation item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
