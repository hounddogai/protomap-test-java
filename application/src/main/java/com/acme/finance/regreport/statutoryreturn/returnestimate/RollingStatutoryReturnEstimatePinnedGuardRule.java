package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public record RollingStatutoryReturnEstimatePinnedGuardRule(int limit) implements RollingStatutoryReturnEstimateRule {
    @Override
    public List<String> check(RollingStatutoryReturnEstimate item) {
        if (item.isPinned() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while pinned", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
