package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public record CappedLimitBreachTemplatePinnedGuardRule(double limit) implements CappedLimitBreachTemplateRule {
    @Override
    public List<String> check(CappedLimitBreachTemplate item) {
        if (item.isPinned() && item.getFxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("fx rate %s exceeds %s while pinned", item.getFxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
