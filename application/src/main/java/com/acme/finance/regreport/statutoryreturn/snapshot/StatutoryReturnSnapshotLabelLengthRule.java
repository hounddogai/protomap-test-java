package com.acme.finance.regreport.statutoryreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnSnapshotLabelLengthRule(int maxLength) implements StatutoryReturnSnapshotRule {
    @Override
    public List<String> check(StatutoryReturnSnapshot item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
