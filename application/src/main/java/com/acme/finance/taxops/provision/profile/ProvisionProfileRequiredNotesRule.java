package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public record ProvisionProfileRequiredNotesRule(String message) implements ProvisionProfileRule {
    @Override
    public List<String> check(ProvisionProfile item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
