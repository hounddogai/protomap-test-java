package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record RegionalFilingSnapshotRequiredOwnerIdRule(String message) implements RegionalFilingSnapshotRule {
    @Override
    public List<String> check(RegionalFilingSnapshot item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
