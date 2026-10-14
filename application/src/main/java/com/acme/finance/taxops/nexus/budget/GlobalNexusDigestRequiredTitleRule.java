package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusDigestRequiredTitleRule(String message) implements GlobalNexusDigestRule {
    @Override
    public List<String> check(GlobalNexusDigest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
