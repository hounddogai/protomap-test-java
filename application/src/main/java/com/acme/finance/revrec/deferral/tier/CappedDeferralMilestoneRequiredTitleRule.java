package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralMilestoneRequiredTitleRule(String message) implements CappedDeferralMilestoneRule {
    @Override
    public List<String> check(CappedDeferralMilestone item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
