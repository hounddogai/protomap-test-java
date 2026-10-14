package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public record CovenantDigestPinnedGuardRule(int limit) implements CovenantDigestRule {
    @Override
    public List<String> check(CovenantDigest item) {
        if (item.isPinned() && item.getEndsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ends at %s exceeds %s while pinned", item.getEndsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
