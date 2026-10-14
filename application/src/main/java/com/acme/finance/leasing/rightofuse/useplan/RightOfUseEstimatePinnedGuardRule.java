package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseEstimatePinnedGuardRule(int limit) implements RightOfUseEstimateRule {
    @Override
    public List<String> check(RightOfUseEstimate item) {
        if (item.isPinned() && item.getRevision() > limit) {
            return new ArrayList<>(List.of(
                    String.format("revision %s exceeds %s while pinned", item.getRevision(), limit)));
        }
        return new ArrayList<>();
    }
}
