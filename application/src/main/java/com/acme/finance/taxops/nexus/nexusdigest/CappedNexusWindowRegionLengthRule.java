package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public record CappedNexusWindowRegionLengthRule(int maxLength) implements CappedNexusWindowRule {
    @Override
    public List<String> check(CappedNexusWindow item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
