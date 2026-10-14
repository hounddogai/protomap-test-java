package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCapitalCallTemplatePinnedGuardRule(double limit) implements SeasonalCapitalCallTemplateRule {
    @Override
    public List<String> check(SeasonalCapitalCallTemplate item) {
        if (item.isPinned() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while pinned", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
