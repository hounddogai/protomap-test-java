package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public record AllocationMilestoneRequiredLedgerCodeRule(String message) implements AllocationMilestoneRule {
    @Override
    public List<String> check(AllocationMilestone item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
