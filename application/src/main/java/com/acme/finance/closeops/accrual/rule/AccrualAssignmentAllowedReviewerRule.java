package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AccrualAssignmentAllowedReviewerRule(List<String> allowed) implements AccrualAssignmentRule {
    @Override
    public List<String> check(AccrualAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is out of range", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
