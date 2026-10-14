package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record PrimaryProvisionSegmentRequiredLocaleRule(String message) implements PrimaryProvisionSegmentRule {
    @Override
    public List<String> check(PrimaryProvisionSegment item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
