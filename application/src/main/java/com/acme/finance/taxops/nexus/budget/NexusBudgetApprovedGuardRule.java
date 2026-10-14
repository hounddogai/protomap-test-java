package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record NexusBudgetApprovedGuardRule(double limit) implements NexusBudgetRule {
    @Override
    public List<String> check(NexusBudget item) {
        if (item.isApproved() && item.getScore() > limit) {
            return new ArrayList<>(List.of(
                    String.format("score %s exceeds %s while approved", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
