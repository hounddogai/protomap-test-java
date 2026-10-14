package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record PrimaryProvisionSegmentTitleLengthRule(int maxLength) implements PrimaryProvisionSegmentRule {
    @Override
    public List<String> check(PrimaryProvisionSegment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
