package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record ProvisionSegmentRequiredDescriptionRule(String message) implements ProvisionSegmentRule {
    @Override
    public List<String> check(ProvisionSegment item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
