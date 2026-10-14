package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public record VarianceManifestRequiredCodeRule(String message) implements VarianceManifestRule {
    @Override
    public List<String> check(VarianceManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
