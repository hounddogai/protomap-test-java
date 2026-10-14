package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record PendingNexusManifestAttemptsRangeRule(int min, int max) implements PendingNexusManifestRule {
    @Override
    public List<String> check(PendingNexusManifest item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
