package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralMilestoneRequiredLabelRule(String message) implements CappedDeferralMilestoneRule {
    @Override
    public List<String> check(CappedDeferralMilestone item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
