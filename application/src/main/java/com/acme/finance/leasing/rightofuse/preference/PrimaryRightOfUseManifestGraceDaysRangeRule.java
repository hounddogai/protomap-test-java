package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseManifestGraceDaysRangeRule(int min, int max) implements PrimaryRightOfUseManifestRule {
    @Override
    public List<String> check(PrimaryRightOfUseManifest item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
