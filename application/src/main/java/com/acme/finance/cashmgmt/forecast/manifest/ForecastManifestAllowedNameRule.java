package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ForecastManifestAllowedNameRule(List<String> allowed) implements ForecastManifestRule {
    @Override
    public List<String> check(ForecastManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is duplicated", item.getName())));
        }
        return new ArrayList<>();
    }
}
