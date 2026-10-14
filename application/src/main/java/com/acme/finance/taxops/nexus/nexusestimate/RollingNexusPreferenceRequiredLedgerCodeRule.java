package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.List;

public record RollingNexusPreferenceRequiredLedgerCodeRule(String message) implements RollingNexusPreferenceRule {
    @Override
    public List<String> check(RollingNexusPreference item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
