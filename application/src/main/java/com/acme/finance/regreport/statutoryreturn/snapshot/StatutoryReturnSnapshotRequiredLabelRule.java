package com.acme.finance.regreport.statutoryreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnSnapshotRequiredLabelRule(String message) implements StatutoryReturnSnapshotRule {
    @Override
    public List<String> check(StatutoryReturnSnapshot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
