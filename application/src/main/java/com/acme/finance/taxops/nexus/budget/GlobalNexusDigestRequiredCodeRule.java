package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusDigestRequiredCodeRule(String message) implements GlobalNexusDigestRule {
    @Override
    public List<String> check(GlobalNexusDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
