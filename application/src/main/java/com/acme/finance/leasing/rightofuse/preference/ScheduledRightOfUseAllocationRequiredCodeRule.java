package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRightOfUseAllocationRequiredCodeRule(
        String message) implements ScheduledRightOfUseAllocationRule {
    @Override
    public List<String> check(ScheduledRightOfUseAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
