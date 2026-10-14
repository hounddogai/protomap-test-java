package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnSnapshotLabelLengthRule(int maxLength) implements LegacyStatutoryReturnSnapshotRule {
    @Override
    public List<String> check(LegacyStatutoryReturnSnapshot item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
