package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveNexusBundleLabelLengthRule(int maxLength) implements AdaptiveNexusBundleRule {
    @Override
    public List<String> check(AdaptiveNexusBundle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
