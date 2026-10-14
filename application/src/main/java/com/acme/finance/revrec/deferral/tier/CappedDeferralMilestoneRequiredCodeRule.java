package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralMilestoneRequiredCodeRule(String message) implements CappedDeferralMilestoneRule {
    @Override
    public List<String> check(CappedDeferralMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
