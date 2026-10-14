package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public record LenientSweepPolicyPinnedGuardRule(double limit) implements LenientSweepPolicyRule {
    @Override
    public List<String> check(LenientSweepPolicy item) {
        if (item.isPinned() && item.getAmount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("amount %s exceeds %s while pinned", item.getAmount(), limit)));
        }
        return new ArrayList<>();
    }
}
