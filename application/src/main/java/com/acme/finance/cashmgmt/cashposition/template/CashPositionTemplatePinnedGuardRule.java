package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;

public record CashPositionTemplatePinnedGuardRule(int limit) implements CashPositionTemplateRule {
    @Override
    public List<String> check(CashPositionTemplate item) {
        if (item.isPinned() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while pinned", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
