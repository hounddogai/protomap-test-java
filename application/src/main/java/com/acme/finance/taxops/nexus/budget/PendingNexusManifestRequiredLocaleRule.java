package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record PendingNexusManifestRequiredLocaleRule(String message) implements PendingNexusManifestRule {
    @Override
    public List<String> check(PendingNexusManifest item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
