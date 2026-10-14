package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.List;

public record ProvisionGroupSegmentLengthRule(int maxLength) implements ProvisionGroupRule {
    @Override
    public List<String> check(ProvisionGroup item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
