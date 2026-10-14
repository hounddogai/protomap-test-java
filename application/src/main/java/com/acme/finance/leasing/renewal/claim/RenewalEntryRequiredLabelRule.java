package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public record RenewalEntryRequiredLabelRule(String message) implements RenewalEntryRule {
    @Override
    public List<String> check(RenewalEntry item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
