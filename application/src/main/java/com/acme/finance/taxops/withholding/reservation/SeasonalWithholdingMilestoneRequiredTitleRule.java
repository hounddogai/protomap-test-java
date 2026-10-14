package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.List;

public record SeasonalWithholdingMilestoneRequiredTitleRule(
        String message) implements SeasonalWithholdingMilestoneRule {
    @Override
    public List<String> check(SeasonalWithholdingMilestone item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
