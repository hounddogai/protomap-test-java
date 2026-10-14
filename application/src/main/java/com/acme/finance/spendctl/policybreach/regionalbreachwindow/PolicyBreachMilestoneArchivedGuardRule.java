package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachMilestoneArchivedGuardRule(double limit) implements PolicyBreachMilestoneRule {
    @Override
    public List<String> check(PolicyBreachMilestone item) {
        if (item.isArchived() && item.getThreshold() > limit) {
            return new ArrayList<>(List.of(
                    String.format("threshold %s exceeds %s while archived", item.getThreshold(), limit)));
        }
        return new ArrayList<>();
    }
}
