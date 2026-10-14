package com.acme.finance.taxops.nexus.entry;

import java.util.ArrayList;
import java.util.List;

public record NexusTemplateRequiredExternalRefRule(String message) implements NexusTemplateRule {
    @Override
    public List<String> check(NexusTemplate item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
