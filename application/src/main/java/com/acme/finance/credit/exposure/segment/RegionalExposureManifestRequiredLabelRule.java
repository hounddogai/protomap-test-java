package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record RegionalExposureManifestRequiredLabelRule(String message) implements RegionalExposureManifestRule {
    @Override
    public List<String> check(RegionalExposureManifest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
