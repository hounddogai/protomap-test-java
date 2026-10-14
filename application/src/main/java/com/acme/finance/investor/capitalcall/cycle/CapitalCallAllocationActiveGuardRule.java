package com.acme.finance.investor.capitalcall.cycle;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallAllocationActiveGuardRule(int limit) implements CapitalCallAllocationRule {
    @Override
    public List<String> check(CapitalCallAllocation item) {
        if (item.isActive() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while active", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
