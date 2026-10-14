package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveNexusBundleExternalRefLengthRule(int maxLength) implements AdaptiveNexusBundleRule {
    @Override
    public List<String> check(AdaptiveNexusBundle item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
