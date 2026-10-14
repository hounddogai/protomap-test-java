package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CommitmentSnapshotAllowedCategoryRule(List<String> allowed) implements CommitmentSnapshotRule {
    @Override
    public List<String> check(CommitmentSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is not allowed", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
