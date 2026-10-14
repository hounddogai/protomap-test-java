package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.List;

public record ProvisionGroupRequiredSegmentRule(String message) implements ProvisionGroupRule {
    @Override
    public List<String> check(ProvisionGroup item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
