package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveNexusBundleRequiredChecksumRule(String message) implements AdaptiveNexusBundleRule {
    @Override
    public List<String> check(AdaptiveNexusBundle item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
