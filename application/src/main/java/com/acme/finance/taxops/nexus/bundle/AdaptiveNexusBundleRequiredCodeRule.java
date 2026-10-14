package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveNexusBundleRequiredCodeRule(String message) implements AdaptiveNexusBundleRule {
    @Override
    public List<String> check(AdaptiveNexusBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
