package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.List;

public record CommitmentSnapshotRequiredCategoryRule(String message) implements CommitmentSnapshotRule {
    @Override
    public List<String> check(CommitmentSnapshot item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
