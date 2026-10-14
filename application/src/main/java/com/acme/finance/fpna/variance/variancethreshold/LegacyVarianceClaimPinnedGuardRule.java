package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceClaimPinnedGuardRule(int limit) implements LegacyVarianceClaimRule {
    @Override
    public List<String> check(LegacyVarianceClaim item) {
        if (item.isPinned() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while pinned", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
