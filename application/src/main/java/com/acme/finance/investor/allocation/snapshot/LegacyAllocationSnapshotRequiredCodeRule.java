package com.acme.finance.investor.allocation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationSnapshotRequiredCodeRule(String message) implements LegacyAllocationSnapshotRule {
    @Override
    public List<String> check(LegacyAllocationSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
