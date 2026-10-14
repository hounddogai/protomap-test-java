package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public record LenientTemplateMilestoneVisibleGuardRule(int limit) implements LenientTemplateMilestoneRule {
    @Override
    public List<String> check(LenientTemplateMilestone item) {
        if (item.isVisible() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while visible", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
