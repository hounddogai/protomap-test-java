package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record RegionalFilingSnapshotOwnerIdLengthRule(int maxLength) implements RegionalFilingSnapshotRule {
    @Override
    public List<String> check(RegionalFilingSnapshot item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
