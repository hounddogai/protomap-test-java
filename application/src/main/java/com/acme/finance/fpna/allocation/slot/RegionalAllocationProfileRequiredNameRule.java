package com.acme.finance.fpna.allocation.slot;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationProfileRequiredNameRule(String message) implements RegionalAllocationProfileRule {
    @Override
    public List<String> check(RegionalAllocationProfile item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
