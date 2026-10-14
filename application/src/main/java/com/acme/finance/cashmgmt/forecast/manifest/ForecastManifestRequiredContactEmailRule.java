package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public record ForecastManifestRequiredContactEmailRule(String message) implements ForecastManifestRule {
    @Override
    public List<String> check(ForecastManifest item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
