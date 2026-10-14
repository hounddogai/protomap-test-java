package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseTierVisibleGuardRule(double limit) implements PrimaryRightOfUseTierRule {
    @Override
    public List<String> check(PrimaryRightOfUseTier item) {
        if (item.isVisible() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while visible", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
