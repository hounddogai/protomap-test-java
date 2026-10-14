package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnSnapshotLocaleLengthRule(
        int maxLength) implements LegacyStatutoryReturnSnapshotRule {
    @Override
    public List<String> check(LegacyStatutoryReturnSnapshot item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
