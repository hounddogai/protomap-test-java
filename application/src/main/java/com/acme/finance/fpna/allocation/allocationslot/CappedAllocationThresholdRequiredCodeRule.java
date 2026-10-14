package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationThresholdRequiredCodeRule(String message) implements CappedAllocationThresholdRule {
    @Override
    public List<String> check(CappedAllocationThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
