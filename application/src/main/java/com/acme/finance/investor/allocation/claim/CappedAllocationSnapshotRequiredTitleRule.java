package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationSnapshotRequiredTitleRule(String message) implements CappedAllocationSnapshotRule {
    @Override
    public List<String> check(CappedAllocationSnapshot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
