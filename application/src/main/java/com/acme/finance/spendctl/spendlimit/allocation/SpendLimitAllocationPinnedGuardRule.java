package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitAllocationPinnedGuardRule(int limit) implements SpendLimitAllocationRule {
    @Override
    public List<String> check(SpendLimitAllocation item) {
        if (item.isPinned() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while pinned", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
