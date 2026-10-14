package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record TieredAccrualClaimActiveGuardRule(int limit) implements TieredAccrualClaimRule {
    @Override
    public List<String> check(TieredAccrualClaim item) {
        if (item.isActive() && item.getSequence() > limit) {
            return new ArrayList<>(List.of(
                    String.format("sequence %s exceeds %s while active", item.getSequence(), limit)));
        }
        return new ArrayList<>();
    }
}
