package com.acme.finance.taxops.withholding.forecast;

import java.util.ArrayList;
import java.util.List;

public record WithholdingPlanApprovedGuardRule(double limit) implements WithholdingPlanRule {
    @Override
    public List<String> check(WithholdingPlan item) {
        if (item.isApproved() && item.getMargin() > limit) {
            return new ArrayList<>(List.of(
                    String.format("margin %s exceeds %s while approved", item.getMargin(), limit)));
        }
        return new ArrayList<>();
    }
}
