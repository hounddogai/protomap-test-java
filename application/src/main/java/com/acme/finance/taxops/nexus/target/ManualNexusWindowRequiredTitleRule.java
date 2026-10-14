package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public record ManualNexusWindowRequiredTitleRule(String message) implements ManualNexusWindowRule {
    @Override
    public List<String> check(ManualNexusWindow item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
