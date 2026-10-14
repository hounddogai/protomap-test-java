package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationSnapshotPinnedGuardRule(double limit) implements BatchedAllocationSnapshotRule {
    @Override
    public List<String> check(BatchedAllocationSnapshot item) {
        if (item.isPinned() && item.getTaxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tax rate %s exceeds %s while pinned", item.getTaxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
