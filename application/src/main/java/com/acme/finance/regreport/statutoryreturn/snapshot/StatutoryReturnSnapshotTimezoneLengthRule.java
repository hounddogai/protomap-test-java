package com.acme.finance.regreport.statutoryreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnSnapshotTimezoneLengthRule(int maxLength) implements StatutoryReturnSnapshotRule {
    @Override
    public List<String> check(StatutoryReturnSnapshot item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
