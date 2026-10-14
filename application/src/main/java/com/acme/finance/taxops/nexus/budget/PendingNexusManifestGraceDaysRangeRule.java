package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record PendingNexusManifestGraceDaysRangeRule(int min, int max) implements PendingNexusManifestRule {
    @Override
    public List<String> check(PendingNexusManifest item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
