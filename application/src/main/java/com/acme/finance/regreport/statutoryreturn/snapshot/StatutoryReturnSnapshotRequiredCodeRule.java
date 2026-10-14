package com.acme.finance.regreport.statutoryreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnSnapshotRequiredCodeRule(String message) implements StatutoryReturnSnapshotRule {
    @Override
    public List<String> check(StatutoryReturnSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
