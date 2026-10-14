package com.acme.finance.revrec.billing.target;

import java.util.ArrayList;
import java.util.List;

public record BillingTargetPinnedGuardRule(int limit) implements BillingTargetRule {
    @Override
    public List<String> check(BillingTarget item) {
        if (item.isPinned() && item.getStartsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("starts at %s exceeds %s while pinned", item.getStartsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
