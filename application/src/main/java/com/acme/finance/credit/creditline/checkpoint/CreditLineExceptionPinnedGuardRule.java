package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CreditLineExceptionPinnedGuardRule(double limit) implements CreditLineExceptionRule {
    @Override
    public List<String> check(CreditLineException item) {
        if (item.isPinned() && item.getMargin() > limit) {
            return new ArrayList<>(List.of(
                    String.format("margin %s exceeds %s while pinned", item.getMargin(), limit)));
        }
        return new ArrayList<>();
    }
}
