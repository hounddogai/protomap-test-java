package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.List;

public record AccrualPolicyPinnedGuardRule(double limit) implements AccrualPolicyRule {
    @Override
    public List<String> check(AccrualPolicy item) {
        if (item.isPinned() && item.getScore() > limit) {
            return new ArrayList<>(List.of(String.format("score %s exceeds %s while pinned", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
