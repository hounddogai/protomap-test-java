package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseSnapshotRequiredNotesRule(String message) implements PrimaryRightOfUseSnapshotRule {
    @Override
    public List<String> check(PrimaryRightOfUseSnapshot item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
