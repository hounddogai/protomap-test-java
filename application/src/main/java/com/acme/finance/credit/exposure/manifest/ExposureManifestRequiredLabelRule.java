package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public record ExposureManifestRequiredLabelRule(String message) implements ExposureManifestRule {
    @Override
    public List<String> check(ExposureManifest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
