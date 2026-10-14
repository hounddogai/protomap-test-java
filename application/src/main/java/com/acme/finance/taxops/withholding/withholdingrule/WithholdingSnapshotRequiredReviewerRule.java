package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public record WithholdingSnapshotRequiredReviewerRule(String message) implements WithholdingSnapshotRule {
    @Override
    public List<String> check(WithholdingSnapshot item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
