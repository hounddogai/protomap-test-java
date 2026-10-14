package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanOverrideRequiredRegionRule(
        String message) implements PendingHeadcountPlanOverrideRule {
    @Override
    public List<String> check(PendingHeadcountPlanOverride item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
