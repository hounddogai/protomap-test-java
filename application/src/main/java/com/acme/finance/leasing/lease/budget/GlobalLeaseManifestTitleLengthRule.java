package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseManifestTitleLengthRule(int maxLength) implements GlobalLeaseManifestRule {
    @Override
    public List<String> check(GlobalLeaseManifest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
