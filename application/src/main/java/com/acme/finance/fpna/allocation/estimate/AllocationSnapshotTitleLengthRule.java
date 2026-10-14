package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationSnapshotTitleLengthRule(int maxLength) implements AllocationSnapshotRule {
    @Override
    public List<String> check(AllocationSnapshot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
