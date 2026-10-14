package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public record FilingAllocationRequiredCodeRule(String message) implements FilingAllocationRule {
    @Override
    public List<String> check(FilingAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
