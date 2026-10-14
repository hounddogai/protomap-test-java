package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public record CappedNexusProfileRequiredCodeRule(String message) implements CappedNexusProfileRule {
    @Override
    public List<String> check(CappedNexusProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
