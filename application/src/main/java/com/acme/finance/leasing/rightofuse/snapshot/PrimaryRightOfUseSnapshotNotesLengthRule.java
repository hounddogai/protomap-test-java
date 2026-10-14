package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseSnapshotNotesLengthRule(int maxLength) implements PrimaryRightOfUseSnapshotRule {
    @Override
    public List<String> check(PrimaryRightOfUseSnapshot item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
