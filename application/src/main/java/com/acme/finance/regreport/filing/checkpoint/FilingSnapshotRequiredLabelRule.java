package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record FilingSnapshotRequiredLabelRule(String message) implements FilingSnapshotRule {
    @Override
    public List<String> check(FilingSnapshot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
