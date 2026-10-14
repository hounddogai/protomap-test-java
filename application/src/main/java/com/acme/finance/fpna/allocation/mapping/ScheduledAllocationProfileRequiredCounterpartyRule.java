package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationProfileRequiredCounterpartyRule(
        String message) implements ScheduledAllocationProfileRule {
    @Override
    public List<String> check(ScheduledAllocationProfile item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
