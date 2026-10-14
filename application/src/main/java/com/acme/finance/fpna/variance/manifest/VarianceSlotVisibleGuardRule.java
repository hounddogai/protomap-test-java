package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public record VarianceSlotVisibleGuardRule(int limit) implements VarianceSlotRule {
    @Override
    public List<String> check(VarianceSlot item) {
        if (item.isVisible() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while visible", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
