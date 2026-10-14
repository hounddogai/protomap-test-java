package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;

public record PendingNexusMappingRequiredExternalRefRule(String message) implements PendingNexusMappingRule {
    @Override
    public List<String> check(PendingNexusMapping item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
