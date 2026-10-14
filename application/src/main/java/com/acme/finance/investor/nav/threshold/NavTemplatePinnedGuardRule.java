package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public record NavTemplatePinnedGuardRule(double limit) implements NavTemplateRule {
    @Override
    public List<String> check(NavTemplate item) {
        if (item.isPinned() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while pinned", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
