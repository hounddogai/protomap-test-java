package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record RegionalFilingSnapshotRequiredCodeRule(String message) implements RegionalFilingSnapshotRule {
    @Override
    public List<String> check(RegionalFilingSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
