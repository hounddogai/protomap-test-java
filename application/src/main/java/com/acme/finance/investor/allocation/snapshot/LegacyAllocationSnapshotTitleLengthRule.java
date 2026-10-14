package com.acme.finance.investor.allocation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationSnapshotTitleLengthRule(int maxLength) implements LegacyAllocationSnapshotRule {
    @Override
    public List<String> check(LegacyAllocationSnapshot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
