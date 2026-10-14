package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitDigestPinnedGuardRule(double limit) implements SpendLimitDigestRule {
    @Override
    public List<String> check(SpendLimitDigest item) {
        if (item.isPinned() && item.getApprovalLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("approval limit %s exceeds %s while pinned", item.getApprovalLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
