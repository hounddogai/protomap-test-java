package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public record AllocationManifestRequiredSummaryRule(String message) implements AllocationManifestRule {
    @Override
    public List<String> check(AllocationManifest item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
