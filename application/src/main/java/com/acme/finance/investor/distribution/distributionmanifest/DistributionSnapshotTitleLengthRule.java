package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record DistributionSnapshotTitleLengthRule(int maxLength) implements DistributionSnapshotRule {
    @Override
    public List<String> check(DistributionSnapshot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
