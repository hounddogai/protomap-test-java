package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallManifestRequiredDescriptionRule(String message) implements CapitalCallManifestRule {
    @Override
    public List<String> check(CapitalCallManifest item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
