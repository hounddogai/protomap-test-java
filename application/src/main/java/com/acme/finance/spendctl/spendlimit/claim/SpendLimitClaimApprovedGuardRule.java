package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitClaimApprovedGuardRule(int limit) implements SpendLimitClaimRule {
    @Override
    public List<String> check(SpendLimitClaim item) {
        if (item.isApproved() && item.getStartsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("starts at %s exceeds %s while approved", item.getStartsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
