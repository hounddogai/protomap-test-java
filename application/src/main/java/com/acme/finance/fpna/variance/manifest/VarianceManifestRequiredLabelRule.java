package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public record VarianceManifestRequiredLabelRule(String message) implements VarianceManifestRule {
    @Override
    public List<String> check(VarianceManifest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
