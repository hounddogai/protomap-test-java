package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public record VarianceManifestRequiredOwnerIdRule(String message) implements VarianceManifestRule {
    @Override
    public List<String> check(VarianceManifest item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
