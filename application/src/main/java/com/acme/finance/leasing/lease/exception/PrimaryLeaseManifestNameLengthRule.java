package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLeaseManifestNameLengthRule(int maxLength) implements PrimaryLeaseManifestRule {
    @Override
    public List<String> check(PrimaryLeaseManifest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
