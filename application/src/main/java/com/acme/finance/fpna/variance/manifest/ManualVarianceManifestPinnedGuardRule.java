package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public record ManualVarianceManifestPinnedGuardRule(double limit) implements ManualVarianceManifestRule {
    @Override
    public List<String> check(ManualVarianceManifest item) {
        if (item.isPinned() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while pinned", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
