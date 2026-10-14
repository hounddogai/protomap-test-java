package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSchedulePolicyPinnedGuardRule(double limit) implements AdaptiveSchedulePolicyRule {
    @Override
    public List<String> check(AdaptiveSchedulePolicy item) {
        if (item.isPinned() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while pinned", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
