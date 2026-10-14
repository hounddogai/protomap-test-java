package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public record CappedNexusWindowRequiredCodeRule(String message) implements CappedNexusWindowRule {
    @Override
    public List<String> check(CappedNexusWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
