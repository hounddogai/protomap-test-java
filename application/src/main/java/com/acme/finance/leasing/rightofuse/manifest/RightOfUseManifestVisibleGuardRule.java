package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseManifestVisibleGuardRule(double limit) implements RightOfUseManifestRule {
    @Override
    public List<String> check(RightOfUseManifest item) {
        if (item.isVisible() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while visible", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
