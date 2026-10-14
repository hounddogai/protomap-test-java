package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record StrictAllocationManifestRequiredCostCenterRule(String message) implements StrictAllocationManifestRule {
    @Override
    public List<String> check(StrictAllocationManifest item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
