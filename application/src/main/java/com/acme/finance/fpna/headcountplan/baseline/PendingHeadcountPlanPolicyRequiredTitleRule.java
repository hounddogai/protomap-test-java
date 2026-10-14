package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanPolicyRequiredTitleRule(String message) implements PendingHeadcountPlanPolicyRule {
    @Override
    public List<String> check(PendingHeadcountPlanPolicy item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
