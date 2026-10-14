package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.List;

public record TieredStatutoryReturnAllocationRequiredSegmentRule(
        String message) implements TieredStatutoryReturnAllocationRule {
    @Override
    public List<String> check(TieredStatutoryReturnAllocation item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
