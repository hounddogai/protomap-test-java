package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationSnapshotTitleLengthRule(int maxLength) implements CappedAllocationSnapshotRule {
    @Override
    public List<String> check(CappedAllocationSnapshot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
