package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public record LenientCreditLineAssignmentVisibleGuardRule(int limit) implements LenientCreditLineAssignmentRule {
    @Override
    public List<String> check(LenientCreditLineAssignment item) {
        if (item.isVisible() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while visible", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
