package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;

public record CappedWithholdingBundlePinnedGuardRule(int limit) implements CappedWithholdingBundleRule {
    @Override
    public List<String> check(CappedWithholdingBundle item) {
        if (item.isPinned() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while pinned", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
