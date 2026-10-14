package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingRightOfUseAllocationRequiredTitleRule(String message) implements PendingRightOfUseAllocationRule {
    @Override
    public List<String> check(PendingRightOfUseAllocation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
