package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseBudgetApprovedGuardRule(int limit) implements RightOfUseBudgetRule {
    @Override
    public List<String> check(RightOfUseBudget item) {
        if (item.isApproved() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while approved", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
