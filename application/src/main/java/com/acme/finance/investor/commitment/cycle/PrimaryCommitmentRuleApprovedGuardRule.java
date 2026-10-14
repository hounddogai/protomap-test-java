package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCommitmentRuleApprovedGuardRule(int limit) implements PrimaryCommitmentRuleRule {
    @Override
    public List<String> check(PrimaryCommitmentRule item) {
        if (item.isApproved() && item.getExpiresAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("expires at %s exceeds %s while approved", item.getExpiresAt(), limit)));
        }
        return new ArrayList<>();
    }
}
