package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public record RollingNexusRequestRequiredGlAccountRule(String message) implements RollingNexusRequestRule {
    @Override
    public List<String> check(RollingNexusRequest item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
